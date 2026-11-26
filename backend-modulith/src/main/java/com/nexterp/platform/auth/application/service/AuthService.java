package com.nexterp.platform.auth.application.service;

import com.nexterp.platform.auth.api.dto.LoginRequest;
import com.nexterp.platform.auth.api.dto.LoginResponse;
import com.nexterp.platform.auth.api.dto.LoginResponse.MenuInfo;
import com.nexterp.platform.auth.domain.model.SysMenu;
import com.nexterp.platform.auth.domain.model.SysPermission;
import com.nexterp.platform.auth.domain.model.SysRole;
import com.nexterp.platform.auth.domain.model.SysUser;
import com.nexterp.platform.auth.domain.repository.SysMenuRepository;
import com.nexterp.platform.auth.domain.repository.SysPermissionRepository;
import com.nexterp.platform.auth.domain.repository.SysRoleRepository;
import com.nexterp.platform.auth.domain.repository.SysUserRepository;
import com.nexterp.platform.auth.infrastructure.security.JwtTokenProvider;
import com.nexterp.shared.security.context.UserContext;
import com.nexterp.shared.security.userdetails.UserInfo;
import com.nexterp.shared.security.utils.JwtUtils;
import com.nexterp.shared.security.properties.JwtProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 认证服务
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final SysUserRepository userRepository;
    private final SysMenuRepository menuRepository;
    private final SysPermissionRepository permissionRepository;
    private final SysRoleRepository roleRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final JwtProperties jwtProperties;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    /**
     * 用户登录
     *
     * @param request 登录请求
     * @return 登录响应
     */
    @Transactional(rollbackFor = Exception.class)
    public LoginResponse login(LoginRequest request) {
        log.info("User login attempt: username={}", request.getUsername());

        // 验证用户名和密码
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // 获取当前租户ID（登录时还未设置到上下文）
        Long tenantId = UserContext.getTenantId();
        if (tenantId == null) {
            tenantId = 0L; // 默认租户ID
        }

        // 查询用户信息
        SysUser user = userRepository.findByUsername(request.getUsername(), tenantId)
            .orElseThrow(() -> new BadCredentialsException("用户名或密码错误"));

        // 验证密码
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("用户名或密码错误");
        }

        // 检查用户状态
        if (user.getStatus() == null || user.getStatus() != 1) {
            throw new BadCredentialsException("账号已被禁用");
        }

        // 检查账号是否过期
        if (user.getExpireTime() != null && user.getExpireTime().isBefore(LocalDateTime.now())) {
            throw new BadCredentialsException("账号已过期");
        }

        // 更新最后登录信息
        user.setLastLoginTime(LocalDateTime.now());
        user.setLastLoginIp(JwtUtils.getClientIP());
        userRepository.save(user);

        // 构建用户详情
        UserInfo userInfo = buildUserDetails(user);

        // 生成令牌
        String accessToken = jwtTokenProvider.generateToken(userInfo);
        String refreshToken = jwtTokenProvider.generateRefreshToken(user.getUsername());

        // 查询用户权限和菜单
        List<String> permissions = permissionRepository.findPermissionCodesByUserId(user.getId(), tenantId);
        List<String> roles = user.getRoles().stream()
            .map(SysRole::getRoleCode)
            .collect(Collectors.toList());

        // 查询用户菜单
        List<SysMenu> menus = menuRepository.findByUserId(user.getId(), tenantId);
        List<MenuInfo> menuTree = buildMenuTree(menus);

        // 构建登录响应
        return LoginResponse.builder()
            .accessToken(accessToken)
            .refreshToken(refreshToken)
            .tokenType("Bearer")
            .expiresIn(jwtProperties.getExpiration())
            .userInfo(convertToUserInfo(userInfo))
            .permissions(permissions)
            .roles(roles)
            .menus(menuTree)
            .build();
    }

    /**
     * 刷新令牌
     *
     * @param refreshToken 刷新令牌
     * @return 新的访问令牌
     */
    public String refreshToken(String refreshToken) {
        // TODO: 实现令牌刷新逻辑
        return null;
    }

    /**
     * 用户登出
     *
     * @param token 令牌
     */
    public void logout(String token) {
        // TODO: 将令牌加入黑名单 (Redis)
        log.info("User logged out");
    }

    /**
     * 构建用户详情
     *
     * <p>角色与权限写入令牌声明,供 @PreAuthorize 鉴权使用。</p>
     *
     * @param user 用户实体
     * @return 用户详情
     */
    private UserInfo buildUserDetails(SysUser user) {
        // JPQL 直查关联表(实体集合懒加载在该链路不可靠,详见联调记录)
        List<String> roles = roleRepository.findRoleCodesByUserId(user.getId());
        List<String> permissions = permissionRepository.findPermissionCodesByUserId(user.getId(), user.getTenantId());
        log.info("构建用户令牌声明: userId={}, roles={}, permissions={}", user.getId(), roles, permissions.size());

        return UserInfo.builder()
            .userId(user.getId())
            .username(user.getUsername())
            .tenantId(user.getTenantId())
            .roles(roles)
            .permissions(permissions)
            .build();
    }

    /**
     * 转换为LoginResponse的UserInfo
     */
    private com.nexterp.platform.auth.api.dto.LoginResponse.UserInfo convertToUserInfo(UserInfo userInfo) {
        return com.nexterp.platform.auth.api.dto.LoginResponse.UserInfo.builder()
            .userId(userInfo.getUserId())
            .username(userInfo.getUsername())
            .build();
    }

    /**
     * 构建菜单树
     *
     * @param menus 菜单列表
     * @return 菜单树
     */
    private List<MenuInfo> buildMenuTree(List<SysMenu> menus) {
        // 获取所有根菜单
        List<MenuInfo> rootMenus = menus.stream()
            .filter(menu -> menu.getParentId() == null)
            .map(this::convertToMenuInfo)
            .collect(Collectors.toList());

        // 递归构建子菜单
        for (MenuInfo rootMenu : rootMenus) {
            buildChildMenus(rootMenu, menus);
        }

        return rootMenus;
    }

    /**
     * 递归构建子菜单
     *
     * @param parentMenu 父菜单
     * @param allMenus   所有菜单
     */
    private void buildChildMenus(MenuInfo parentMenu, List<SysMenu> allMenus) {
        List<MenuInfo> children = allMenus.stream()
            .filter(menu -> parentMenu.getId().equals(menu.getParentId()))
            .map(this::convertToMenuInfo)
            .collect(Collectors.toList());

        for (MenuInfo child : children) {
            buildChildMenus(child, allMenus);
        }

        if (!children.isEmpty()) {
            parentMenu.setChildren(children);
        }
    }

    /**
     * 转换为菜单VO
     *
     * @param menu 菜单实体
     * @return 菜单VO
     */
    private MenuInfo convertToMenuInfo(SysMenu menu) {
        return MenuInfo.builder()
            .id(menu.getId())
            .parentId(menu.getParentId())
            .name(menu.getMenuName())
            .type(menu.getMenuType())
            .path(menu.getPath())
            .component(menu.getComponent())
            .query(menu.getQuery())
            .icon(menu.getIcon())
            .orderNum(menu.getOrderNum())
            .visible(menu.getVisible())
            .permission(menu.getPermission())
            .build();
    }
}
