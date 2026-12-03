'use client';

import { useState, useEffect, useCallback } from 'react';
import {
  Card, Table, Button, Form, Input, Select, Tag, message, Modal, Tabs,
} from 'antd';
import { PlusOutlined, ReloadOutlined } from '@ant-design/icons';
import { postingRuleApi } from '@/lib/api/engine';
import type { FiPostingRule } from '@/types/engine';

const EVENT_TABS = [
  { key: 'SD_BILLING', label: '销售开票 (SD_BILLING)' },
  { key: 'MM_GR', label: '收货 (MM_GR)' },
  { key: 'MM_INVOICE', label: '发票校验 (MM_INVOICE)' },
  { key: 'MM_GI', label: '发货 (MM_GI)' },
];

const AMOUNT_SOURCE = [
  { value: 'GROSS', label: '总额' },
  { value: 'NET', label: '净额' },
  { value: 'TAX', label: '税额' },
  { value: 'ZERO', label: '零金额' },
];

const PARTNER_SOURCE = [
  { value: 'NONE', label: '无伙伴' },
  { value: 'EVENT_CUSTOMER', label: '客户(事件)' },
  { value: 'EVENT_VENDOR', label: '供应商(事件)' },
];

export default function PostingRulesPage() {
  const [loading, setLoading] = useState(false);
  const [rules, setRules] = useState<FiPostingRule[]>([]);
  const [activeEvent, setActiveEvent] = useState('SD_BILLING');
  const [editVisible, setEditVisible] = useState(false);
  const [editingRule, setEditingRule] = useState<FiPostingRule | null>(null);
  const [form] = Form.useForm();

  const fetchRules = useCallback(async () => {
    setLoading(true);
    try {
      const res = await postingRuleApi.list(1);
      setRules(res.data || []);
    } catch {
      // 保持空
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => { fetchRules(); }, [fetchRules]);

  const openEdit = (rule: FiPostingRule) => {
    setEditingRule(rule);
    form.setFieldsValue(rule);
    setEditVisible(true);
  };

  const handleSave = async () => {
    const values = await form.validateFields();
    if (!editingRule) return;
    await postingRuleApi.update(editingRule.id, values);
    message.success('记账规则已更新(新单据即生效,零代码)');
    setEditVisible(false);
    fetchRules();
  };

  const eventRules = rules.filter(r => r.businessEvent === activeEvent);

  const columns = [
    { title: '行号', dataIndex: 'lineItem', key: 'lineItem', width: 60 },
    {
      title: '借贷', dataIndex: 'debitCredit', key: 'debitCredit', width: 70,
      render: (d: string) => <Tag color={d === 'D' ? 'green' : 'red'}>{d === 'D' ? '借' : '贷'}</Tag>,
    },
    { title: '科目', dataIndex: 'accountCode', key: 'accountCode', width: 100 },
    { title: '科目名称', dataIndex: 'accountName', key: 'accountName' },
    {
      title: '金额来源', dataIndex: 'amountSource', key: 'amountSource', width: 100,
      render: (s: string) => AMOUNT_SOURCE.find(a => a.value === s)?.label ?? s,
    },
    {
      title: '伙伴来源', dataIndex: 'partnerSource', key: 'partnerSource', width: 120,
      render: (s: string) => PARTNER_SOURCE.find(p => p.value === s)?.label ?? s,
    },
    { title: '文本模板', dataIndex: 'itemTextTemplate', key: 'itemTextTemplate' },
    {
      title: '操作', key: 'actions', width: 80,
      render: (_: unknown, record: FiPostingRule) => (
        <Button size="small" onClick={() => openEdit(record)}>编辑</Button>
      ),
    },
  ];

  return (
    <div style={{ padding: 24 }}>
      <Card
        title="自动记账规则 (E3 引擎配置面)"
        extra={<Button icon={<ReloadOutlined />} onClick={fetchRules}>刷新</Button>}
      >
        <Tabs
          items={EVENT_TABS.map(t => ({ key: t.key, label: t.label }))}
          activeKey={activeEvent}
          onChange={setActiveEvent}
          style={{ marginBottom: 16 }}
        />
        <Table
          columns={columns}
          dataSource={eventRules}
          rowKey="id"
          loading={loading}
          pagination={false}
          size="small"
        />
      </Card>

      <Modal
        title={`编辑规则 - ${editingRule?.businessEvent ?? ''} 行 ${editingRule?.lineItem ?? ''}`}
        open={editVisible}
        onOk={handleSave}
        onCancel={() => setEditVisible(false)}
      >
        <Form form={form} layout="vertical">
          <Form.Item label="科目编码" name="accountCode" rules={[{ required: true }]}>
            <Input />
          </Form.Item>
          <Form.Item label="科目名称" name="accountName">
            <Input />
          </Form.Item>
          <Form.Item label="借贷方向" name="debitCredit" rules={[{ required: true }]}>
            <Select options={[{ value: 'D', label: '借' }, { value: 'C', label: '贷' }]} />
          </Form.Item>
          <Form.Item label="金额来源" name="amountSource" rules={[{ required: true }]}>
            <Select options={AMOUNT_SOURCE} />
          </Form.Item>
          <Form.Item label="伙伴来源" name="partnerSource">
            <Select options={PARTNER_SOURCE} />
          </Form.Item>
          <Form.Item label="行文本模板 ({doc} 为单据号占位)" name="itemTextTemplate">
            <Input />
          </Form.Item>
        </Form>
      </Modal>
    </div>
  );
}
