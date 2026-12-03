'use client';

import { useState, useEffect, useCallback } from 'react';
import {
  Card, Table, Button, Form, Input, Tag, Space, Statistic, Row, Col,
  message, Modal, Descriptions,
} from 'antd';
import { PlayCircleOutlined, ReloadOutlined } from '@ant-design/icons';
import { mrpApi } from '@/lib/api/engine';
import type { MrpRunHeader, MrpPlannedOrder } from '@/types/engine';

const STATUS_MAP: Record<string, { label: string; color: string }> = {
  RUNNING: { label: '运行中', color: 'processing' },
  COMPLETED: { label: '已完成', color: 'green' },
  FAILED: { label: '失败', color: 'red' },
};

export default function MrpRunPage() {
  const [loading, setLoading] = useState(false);
  const [runs, setRuns] = useState<MrpRunHeader[]>([]);
  const [form] = Form.useForm();
  const [detailRun, setDetailRun] = useState<MrpRunHeader | null>(null);
  const [plannedOrders, setPlannedOrders] = useState<MrpPlannedOrder[]>([]);
  const [detailVisible, setDetailVisible] = useState(false);

  const fetchRuns = useCallback(async () => {
    setLoading(true);
    try {
      const res = await mrpApi.listRuns(1);
      setRuns(res.data || []);
    } catch {
      // 保持空
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => { fetchRuns(); }, [fetchRuns]);

  const handleRun = async () => {
    const values = await form.validateFields();
    const plantIds = values.plantIds
      ? values.plantIds.split(',').map((s: string) => Number(s.trim())).filter(Boolean)
      : undefined;
    const hide = message.loading('MRP 运行中...', 0);
    try {
      const res = await mrpApi.run({ tenantId: 1, plantIds });
      message.success(`MRP 运行完成: ${res.data}`);
      fetchRuns();
    } finally {
      hide();
    }
  };

  const showDetail = async (run: MrpRunHeader) => {
    setDetailRun(run);
    setDetailVisible(true);
    const res = await mrpApi.getPlannedOrders(run.runNo);
    setPlannedOrders(res.data || []);
  };

  const columns = [
    { title: '运行号', dataIndex: 'runNo', key: 'runNo' },
    {
      title: '状态', dataIndex: 'status', key: 'status',
      render: (s: string) => {
        const m = STATUS_MAP[s] || { label: s, color: 'default' };
        return <Tag color={m.color}>{m.label}</Tag>;
      },
    },
    { title: '物料数', dataIndex: 'materialCount', key: 'materialCount' },
    { title: '需求行', dataIndex: 'demandCount', key: 'demandCount' },
    { title: '供给行', dataIndex: 'supplyCount', key: 'supplyCount' },
    { title: '计划订单', dataIndex: 'plannedOrderCount', key: 'plannedOrderCount' },
    { title: '自动 PR', dataIndex: 'prCount', key: 'prCount' },
    { title: '开始时间', dataIndex: 'startedAt', key: 'startedAt' },
    {
      title: '操作', key: 'actions',
      render: (_: unknown, record: MrpRunHeader) => (
        <Button size="small" onClick={() => showDetail(record)}>计划订单</Button>
      ),
    },
  ];

  const plannedColumns = [
    { title: '物料', dataIndex: 'materialId', key: 'materialId' },
    { title: '工厂', dataIndex: 'plantId', key: 'plantId' },
    {
      title: '类型', dataIndex: 'orderType', key: 'orderType',
      render: (t: string) => (
        <Tag color={t === 'PURCHASE' ? 'blue' : 'purple'}>
          {t === 'PURCHASE' ? '采购' : '生产'}
        </Tag>
      ),
    },
    { title: '数量', dataIndex: 'quantity', key: 'quantity' },
    { title: '开始日', dataIndex: 'startDate', key: 'startDate' },
    { title: '完成日', dataIndex: 'finishDate', key: 'finishDate' },
    {
      title: '状态', dataIndex: 'status', key: 'status',
      render: (s: string) => <Tag>{s}</Tag>,
    },
  ];

  const latestRun = runs[0];

  return (
    <div style={{ padding: 24 }}>
      <Card
        title="MRP 运行 (E2 物料需求计划引擎)"
        extra={<Button icon={<ReloadOutlined />} onClick={fetchRuns}>刷新</Button>}
      >
        <Form form={form} layout="inline" style={{ marginBottom: 16 }}>
          <Form.Item label="工厂范围(逗号分隔,空=全部)" name="plantIds">
            <Input placeholder="如 1000,2000" style={{ width: 220 }} />
          </Form.Item>
          <Form.Item>
            <Button type="primary" icon={<PlayCircleOutlined />} onClick={handleRun}>
              执行 MRP
            </Button>
          </Form.Item>
        </Form>

        {latestRun && (
          <Row gutter={16} style={{ marginBottom: 24 }}>
            <Col span={6}><Statistic title="最近运行" value={latestRun.runNo} /></Col>
            <Col span={6}><Statistic title="计划订单" value={latestRun.plannedOrderCount ?? 0} /></Col>
            <Col span={6}><Statistic title="自动采购申请" value={latestRun.prCount ?? 0} /></Col>
            <Col span={6}>
              <Statistic title="状态" value={STATUS_MAP[latestRun.status]?.label ?? latestRun.status} />
            </Col>
          </Row>
        )}

        <Table
          columns={columns}
          dataSource={runs}
          rowKey="id"
          loading={loading}
          pagination={{ defaultPageSize: 10 }}
        />
      </Card>

      <Modal
        title={`运行详情 - ${detailRun?.runNo ?? ''}`}
        open={detailVisible}
        onCancel={() => setDetailVisible(false)}
        footer={null}
        width={900}
      >
        {detailRun && (
          <Descriptions bordered size="small" column={2} style={{ marginBottom: 16 }}>
            <Descriptions.Item label="范围">{detailRun.scopeJson}</Descriptions.Item>
            <Descriptions.Item label="统计">
              物料 {detailRun.materialCount} / 需求 {detailRun.demandCount} / 供给 {detailRun.supplyCount}
            </Descriptions.Item>
          </Descriptions>
        )}
        <Table
          columns={plannedColumns}
          dataSource={plannedOrders}
          rowKey="id"
          size="small"
          pagination={false}
        />
      </Modal>
    </div>
  );
}
