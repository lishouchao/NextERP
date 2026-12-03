'use client';

import { useState, useEffect, useCallback } from 'react';
import {
  Card, Table, Button, Select, Space, Statistic, Row, Col, Tag, message, Modal,
  Input, Form, InputNumber,
} from 'antd';
import { ReloadOutlined } from '@ant-design/icons';
import { openItemApi } from '@/lib/api/engine';
import type { OpenItemAgingRow, FiOpenItem } from '@/types/engine';

export default function OpenItemsPage() {
  const [loading, setLoading] = useState(false);
  const [openItemType, setOpenItemType] = useState('AR');
  const [agingRows, setAgingRows] = useState<OpenItemAgingRow[]>([]);
  const [items, setItems] = useState<FiOpenItem[]>([]);
  const [clearVisible, setClearVisible] = useState(false);
  const [clearing, setClearing] = useState(false);
  const [selectedKeys, setSelectedKeys] = useState<React.Key[]>([]);
  const [form] = Form.useForm();

  const fetchData = useCallback(async () => {
    setLoading(true);
    try {
      const [agingRes, itemsRes] = await Promise.all([
        openItemApi.aging(1, openItemType),
        openItemApi.list(1, openItemType),
      ]);
      setAgingRows(agingRes.data || []);
      setItems(itemsRes.data || []);
    } catch {
      // 保持空
    } finally {
      setLoading(false);
    }
  }, [openItemType]);

  useEffect(() => { fetchData(); }, [fetchData]);

  const handleClear = async () => {
    const values = await form.validateFields();
    const selected = items.filter(i => selectedKeys.includes(i.id));
    if (selected.length === 0) {
      message.warning('请选择要清账的行');
      return;
    }
    setClearing(true);
    try {
      await openItemApi.clear({
        tenantId: 1,
        clearingFiscalYear: values.clearingFiscalYear,
        clearingDocId: values.clearingDocId,
        refs: selected.map(i => ({
          refFiscalYear: i.refFiscalYear,
          refEntryId: i.refEntryId,
          refLineItem: i.refLineItem,
        })),
      });
      message.success(`已清账 ${selected.length} 笔`);
      setClearVisible(false);
      setSelectedKeys([]);
      form.resetFields();
      fetchData();
    } finally {
      setClearing(false);
    }
  };

  const totalBuckets = agingRows.reduce(
    (acc, r) => ({
      b0: acc.b0 + Number(r.bucket0to30 || 0),
      b1: acc.b1 + Number(r.bucket31to60 || 0),
      b2: acc.b2 + Number(r.bucket61to90 || 0),
      b3: acc.b3 + Number(r.bucket90plus || 0),
    }),
    { b0: 0, b1: 0, b2: 0, b3: 0 },
  );

  const columns = [
    { title: '伙伴', dataIndex: 'partnerId', key: 'partnerId' },
    { title: '金额', dataIndex: 'amount', key: 'amount' },
    {
      title: '类型', dataIndex: 'openItemType', key: 'openItemType',
      render: (t: string) => <Tag color={t === 'AR' ? 'blue' : 'orange'}>{t === 'AR' ? '应收' : '应付'}</Tag>,
    },
    { title: '凭证行', key: 'ref', render: (_: unknown, r: FiOpenItem) => `${r.refFiscalYear}/${r.refEntryId}-${r.refLineItem}` },
    { title: '单据日', dataIndex: 'documentDate', key: 'documentDate' },
    { title: '到期日', dataIndex: 'dueDate', key: 'dueDate' },
    {
      title: '状态', dataIndex: 'clearingStatus', key: 'clearingStatus',
      render: (s: string) => <Tag color={s === 'OPEN' ? 'gold' : 'green'}>{s === 'OPEN' ? '未清' : '已清'}</Tag>,
    },
  ];

  return (
    <div style={{ padding: 24 }}>
      <Card
        title="未清项账龄 (E3 AR/AP 子账簿,对标 BSID/BSIK)"
        extra={
          <Space>
            <Select
              value={openItemType}
              onChange={setOpenItemType}
              options={[{ value: 'AR', label: '应收 (AR)' }, { value: 'AP', label: '应付 (AP)' }]}
              style={{ width: 140 }}
            />
            <Button icon={<ReloadOutlined />} onClick={fetchData}>刷新</Button>
            <Button type="primary" disabled={selectedKeys.length === 0}
                    onClick={() => setClearVisible(true)}>
              清账 ({selectedKeys.length})
            </Button>
          </Space>
        }
      >
        <Row gutter={16} style={{ marginBottom: 24 }}>
          <Col span={5}><Statistic title="0-30 天" value={totalBuckets.b0} precision={2} /></Col>
          <Col span={5}><Statistic title="31-60 天" value={totalBuckets.b1} precision={2} /></Col>
          <Col span={5}><Statistic title="61-90 天" value={totalBuckets.b2} precision={2} /></Col>
          <Col span={5}><Statistic title="90 天以上" value={totalBuckets.b3} precision={2} valueStyle={{ color: '#cf1322' }} /></Col>
          <Col span={4}><Statistic title="未清笔数" value={items.length} /></Col>
        </Row>

        <Table
          columns={columns}
          dataSource={items}
          rowKey="id"
          loading={loading}
          rowSelection={{ selectedRowKeys: selectedKeys, onChange: setSelectedKeys }}
          pagination={{ defaultPageSize: 15 }}
          size="small"
        />
      </Card>

      <Modal
        title="清账确认"
        open={clearVisible}
        onOk={handleClear}
        confirmLoading={clearing}
        onCancel={() => setClearVisible(false)}
      >
        <p>将清账 {selectedKeys.length} 笔,清账后回写凭证行三字段并发布 OpenItemCleared 事件。</p>
        <Form form={form} layout="vertical">
          <Form.Item label="清账凭证年度" name="clearingFiscalYear" rules={[{ required: true }]}
                     initialValue={new Date().getFullYear()}>
            <InputNumber min={2000} max={2100} style={{ width: '100%' }} />
          </Form.Item>
          <Form.Item label="清账凭证 ID" name="clearingDocId" rules={[{ required: true }]}>
            <Input placeholder="如收款凭证 ID" />
          </Form.Item>
        </Form>
      </Modal>
    </div>
  );
}
