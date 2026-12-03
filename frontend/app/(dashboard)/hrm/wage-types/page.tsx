'use client';

import { useState, useEffect, useCallback } from 'react';
import {
  Card, Table, Button, Form, Input, InputNumber, Select, Switch, Tag, Space,
  message, Modal, Popconfirm,
} from 'antd';
import { PlusOutlined, ReloadOutlined } from '@ant-design/icons';
import { wageTypeApi } from '@/lib/api/engine';
import type { HrWageType, WageTypeFormData } from '@/types/engine';

const CATEGORY = [
  { value: '1', label: '基本工资' }, { value: '2', label: '津贴' },
  { value: '3', label: '奖金' }, { value: '4', label: '扣款' },
  { value: '5', label: '社保' }, { value: '6', label: '公积金' },
  { value: '7', label: '个税' }, { value: '8', label: '其他' },
];

const CALC_TYPE = [
  { value: '1', label: '固定金额', color: 'blue' },
  { value: '2', label: '按比例', color: 'green' },
  { value: '3', label: '结构化估值', color: 'purple' },
  { value: '4', label: '累进税率', color: 'red' },
];

const VALUATION_BASE = [
  { value: 1, label: '固定额' },
  { value: 2, label: 'IT0008 工资项' },
  { value: 3, label: '月度统计值' },
  { value: 4, label: '社保基数' },
  { value: 5, label: '公积金基数' },
  { value: 6, label: '前序工资类型' },
  { value: 7, label: '应税剩余' },
];

const OPERATOR = [
  { value: 'ADD', label: '加' },
  { value: 'SUBTRACT', label: '减' },
  { value: 'MULTIPLY_RATIO', label: '乘比例' },
  { value: 'TAX_PROGRESSIVE', label: '累进税' },
];

export default function WageTypesPage() {
  const [loading, setLoading] = useState(false);
  const [wageTypes, setWageTypes] = useState<HrWageType[]>([]);
  const [editVisible, setEditVisible] = useState(false);
  const [editing, setEditing] = useState<HrWageType | null>(null);
  const [form] = Form.useForm();

  const fetchWageTypes = useCallback(async () => {
    setLoading(true);
    try {
      const res = await wageTypeApi.listAll(1);
      setWageTypes(res.data || []);
    } catch {
      // 保持空
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => { fetchWageTypes(); }, [fetchWageTypes]);

  const openCreate = () => {
    setEditing(null);
    form.resetFields();
    setEditVisible(true);
  };

  const openEdit = (record: HrWageType) => {
    setEditing(record);
    form.setFieldsValue(record);
    setEditVisible(true);
  };

  const handleSave = async () => {
    const values = await form.validateFields();
    const payload: WageTypeFormData = { ...values, tenantId: 1 };
    if (editing) {
      await wageTypeApi.update(editing.id, payload);
      message.success('工资项已更新(下次运行即生效,零代码)');
    } else {
      await wageTypeApi.create(payload);
      message.success('工资项已创建');
    }
    setEditVisible(false);
    fetchWageTypes();
  };

  const handleDelete = async (id: number) => {
    await wageTypeApi.delete(id);
    message.success('已删除');
    fetchWageTypes();
  };

  const columns = [
    { title: '编码', dataIndex: 'wageTypeCode', key: 'wageTypeCode', width: 80 },
    { title: '名称', dataIndex: 'wageTypeName', key: 'wageTypeName' },
    {
      title: '分类', dataIndex: 'wageCategory', key: 'wageCategory', width: 100,
      render: (c: string) => CATEGORY.find(x => x.value === c)?.label ?? c,
    },
    {
      title: '计算类型', dataIndex: 'calcType', key: 'calcType', width: 110,
      render: (t: string) => {
        const m = CALC_TYPE.find(x => x.value === t);
        return <Tag color={m?.color}>{m?.label ?? t}</Tag>;
      },
    },
    {
      title: '估值基准', dataIndex: 'valuationBase', key: 'valuationBase', width: 120,
      render: (v?: number) => (v ? VALUATION_BASE.find(x => x.value === v)?.label ?? v : '-'),
    },
    { title: '基准载荷', dataIndex: 'baseWageTypeCode', key: 'baseWageTypeCode', width: 120 },
    { title: '固定额', dataIndex: 'fixedAmount', key: 'fixedAmount', width: 90 },
    { title: '比例%', dataIndex: 'ratio', key: 'ratio', width: 80 },
    {
      title: '方向', dataIndex: 'dcIndicator', key: 'dcIndicator', width: 70,
      render: (d: string) => <Tag color={d === 'D' ? 'green' : 'red'}>{d === 'D' ? '应发' : '扣款'}</Tag>,
    },
    { title: '排序', dataIndex: 'sortOrder', key: 'sortOrder', width: 60 },
    {
      title: '应税', dataIndex: 'isTaxable', key: 'isTaxable', width: 70,
      render: (v: boolean) => (v ? '是' : '否'),
    },
    {
      title: '操作', key: 'actions', width: 130,
      render: (_: unknown, record: HrWageType) => (
        <Space>
          <Button size="small" onClick={() => openEdit(record)}>编辑</Button>
          <Popconfirm title="删除该工资项?" onConfirm={() => handleDelete(record.id)}>
            <Button size="small" danger>删除</Button>
          </Popconfirm>
        </Space>
      ),
    },
  ];

  return (
    <div style={{ padding: 24 }}>
      <Card
        title="工资项配置 (E4 结构化估值特征,对标 T512W)"
        extra={
          <Space>
            <Button icon={<ReloadOutlined />} onClick={fetchWageTypes}>刷新</Button>
            <Button type="primary" icon={<PlusOutlined />} onClick={openCreate}>新建工资项</Button>
          </Space>
        }
      >
        <Table
          columns={columns}
          dataSource={wageTypes}
          rowKey="id"
          loading={loading}
          pagination={{ defaultPageSize: 15 }}
          size="small"
          scroll={{ x: 1100 }}
        />
      </Card>

      <Modal
        title={editing ? `编辑工资项 ${editing.wageTypeCode}` : '新建工资项'}
        open={editVisible}
        onOk={handleSave}
        onCancel={() => setEditVisible(false)}
        width={600}
      >
        <Form form={form} layout="vertical" initialValues={{
          calcType: '1', dcIndicator: 'D', sortOrder: 100,
          isTaxable: true, isSocialBase: false, isFundBase: false, status: 1,
        }}>
          <Space style={{ display: 'flex' }}>
            <Form.Item label="编码" name="wageTypeCode" rules={[{ required: true }]}
                       style={{ width: 200 }}>
              <Input maxLength={4} disabled={!!editing} />
            </Form.Item>
            <Form.Item label="名称" name="wageTypeName" rules={[{ required: true }]}
                       style={{ width: 300 }}>
              <Input />
            </Form.Item>
          </Space>
          <Space style={{ display: 'flex' }}>
            <Form.Item label="分类" name="wageCategory" rules={[{ required: true }]} style={{ width: 160 }}>
              <Select options={CATEGORY} />
            </Form.Item>
            <Form.Item label="计算类型" name="calcType" rules={[{ required: true }]} style={{ width: 160 }}>
              <Select options={CALC_TYPE.map(c => ({ value: c.value, label: c.label }))} />
            </Form.Item>
            <Form.Item label="方向" name="dcIndicator" rules={[{ required: true }]} style={{ width: 120 }}>
              <Select options={[{ value: 'D', label: '应发' }, { value: 'C', label: '扣款' }]} />
            </Form.Item>
          </Space>
          <Space style={{ display: 'flex' }}>
            <Form.Item label="估值基准" name="valuationBase" style={{ width: 160 }}>
              <Select options={VALUATION_BASE} allowClear />
            </Form.Item>
            <Form.Item label="基准载荷 (IT0008键/统计键/前序编码)" name="baseWageTypeCode" style={{ width: 280 }}>
              <Input placeholder="basicSalary / overtimeHoursNormal / 1001" />
            </Form.Item>
            <Form.Item label="运算符" name="operator" style={{ width: 130 }}>
              <Select options={OPERATOR} allowClear />
            </Form.Item>
          </Space>
          <Space style={{ display: 'flex' }}>
            <Form.Item label="固定额" name="fixedAmount" style={{ width: 150 }}>
              <InputNumber style={{ width: '100%' }} />
            </Form.Item>
            <Form.Item label="比例%" name="ratio" style={{ width: 150 }}>
              <InputNumber style={{ width: '100%' }} />
            </Form.Item>
            <Form.Item label="排序" name="sortOrder" style={{ width: 100 }}>
              <InputNumber min={0} style={{ width: '100%' }} />
            </Form.Item>
          </Space>
          <Space size={32}>
            <Form.Item label="应税" name="isTaxable" valuePropName="checked"><Switch /></Form.Item>
            <Form.Item label="计社保基数" name="isSocialBase" valuePropName="checked"><Switch /></Form.Item>
            <Form.Item label="计公积金基数" name="isFundBase" valuePropName="checked"><Switch /></Form.Item>
          </Space>
        </Form>
      </Modal>
    </div>
  );
}
