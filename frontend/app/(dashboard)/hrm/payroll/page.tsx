'use client';

import { useState, useEffect, useCallback } from 'react';
import {
  Card, Table, Button, Form, InputNumber, Select, Modal, Steps, Tag, Space,
  Statistic, Row, Col, message, Popconfirm,
} from 'antd';
import { PlayCircleOutlined, CheckCircleOutlined, RedoOutlined, ReloadOutlined, PlusOutlined } from '@ant-design/icons';
import { payrollRunApi } from '@/lib/api/engine';
import type { HrPayrollRun } from '@/types/engine';

const STATUS_MAP: Record<string, { label: string; color: string }> = {
  '1': { label: '已释放', color: 'blue' },
  '2': { label: '已试算', color: 'orange' },
  '3': { label: '已确认', color: 'green' },
  '4': { label: '已修正', color: 'default' },
};

export default function PayrollRunPage() {
  const [loading, setLoading] = useState(false);
  const [runs, setRuns] = useState<HrPayrollRun[]>([]);
  const [createVisible, setCreateVisible] = useState(false);
  const [form] = Form.useForm();

  const fetchRuns = useCallback(async () => {
    setLoading(true);
    try {
      const res = await payrollRunApi.list(1);
      setRuns(res.data || []);
    } catch {
      // 接口异常保持空列表
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => { fetchRuns(); }, [fetchRuns]);

  const handleCreate = async () => {
    const values = await form.validateFields();
    const res = await payrollRunApi.create({
      tenantId: 1,
      year: values.year,
      month: values.month,
      companyCode: values.companyCode,
    });
    message.success(`薪资运行已创建: ${res.data}`);
    setCreateVisible(false);
    form.resetFields();
    fetchRuns();
  };

  const handleSimulate = async (runNo: string) => {
    const hide = message.loading('试算中...', 0);
    try {
      const res = await payrollRunApi.simulate(runNo, 1);
      const run = res.data;
      message.success(`试算完成: 员工 ${run?.employeeCount ?? 0} 人,应发 ${run?.totalGross ?? 0},实发 ${run?.totalNet ?? 0}`);
      fetchRuns();
    } finally {
      hide();
    }
  };

  const handleConfirm = async (runNo: string) => {
    const res = await payrollRunApi.confirm(runNo, 1, 'admin');
    message.success(`已确认: ${res.data?.runNo},实发合计 ${res.data?.totalNet ?? 0}`);
    fetchRuns();
  };

  const handleCorrect = async (runNo: string) => {
    const res = await payrollRunApi.correct(runNo, 1);
    message.success(`修正运行已创建: ${res.data}`);
    fetchRuns();
  };

  const columns = [
    { title: '运行号', dataIndex: 'runNo', key: 'runNo' },
    { title: '期间', dataIndex: 'payrollPeriod', key: 'payrollPeriod' },
    {
      title: '状态', dataIndex: 'status', key: 'status',
      render: (s: string) => {
        const m = STATUS_MAP[s] || { label: s, color: 'default' };
        return <Tag color={m.color}>{m.label}</Tag>;
      },
    },
    { title: '员工数', dataIndex: 'employeeCount', key: 'employeeCount' },
    {
      title: '应发合计', dataIndex: 'totalGross', key: 'totalGross',
      render: (v?: number) => (v != null ? v.toLocaleString() : '-'),
    },
    {
      title: '个税合计', dataIndex: 'totalTax', key: 'totalTax',
      render: (v?: number) => (v != null ? v.toLocaleString() : '-'),
    },
    {
      title: '实发合计', dataIndex: 'totalNet', key: 'totalNet',
      render: (v?: number) => (v != null ? v.toLocaleString() : '-'),
    },
    { title: '确认人', dataIndex: 'confirmedBy', key: 'confirmedBy' },
    {
      title: '操作', key: 'actions',
      render: (_: unknown, record: HrPayrollRun) => (
        <Space>
          {record.status === '1' && (
            <Button size="small" icon={<PlayCircleOutlined />}
                    onClick={() => handleSimulate(record.runNo)}>试算</Button>
          )}
          {record.status === '2' && (
            <Popconfirm title="确认本次薪资计算?" onConfirm={() => handleConfirm(record.runNo)}>
              <Button size="small" type="primary" icon={<CheckCircleOutlined />}>确认</Button>
            </Popconfirm>
          )}
          {record.status === '3' && (
            <Button size="small" icon={<RedoOutlined />}
                    onClick={() => handleCorrect(record.runNo)}>修正</Button>
          )}
        </Space>
      ),
    },
  ];

  const latestRun = runs[0];

  return (
    <div style={{ padding: 24 }}>
      <Card
        title="薪资运行 (E4 薪资引擎)"
        extra={
          <Space>
            <Button icon={<ReloadOutlined />} onClick={fetchRuns}>刷新</Button>
            <Button type="primary" icon={<PlusOutlined />} onClick={() => setCreateVisible(true)}>创建运行</Button>
          </Space>
        }
      >
        <Steps
          current={latestRun ? Number(latestRun.status) - 1 : -1}
          items={[
            { title: '释放', description: '创建运行' },
            { title: '试算', description: '引擎逐员工计算' },
            { title: '确认', description: '批量审批+事件外化' },
            { title: '修正', description: '重算覆盖' },
          ]}
          style={{ marginBottom: 24 }}
        />

        {latestRun && (
          <Row gutter={16} style={{ marginBottom: 24 }}>
            <Col span={6}><Statistic title="最近运行" value={latestRun.runNo} /></Col>
            <Col span={6}><Statistic title="员工数" value={latestRun.employeeCount ?? 0} /></Col>
            <Col span={6}><Statistic title="应发合计" value={latestRun.totalGross ?? 0} precision={2} /></Col>
            <Col span={6}><Statistic title="实发合计" value={latestRun.totalNet ?? 0} precision={2} /></Col>
          </Row>
        )}

        <Table
          columns={columns}
          dataSource={runs}
          rowKey="id"
          loading={loading}
          pagination={{ defaultPageSize: 10, showSizeChanger: true }}
        />
      </Card>

      <Modal
        title="创建薪资运行"
        open={createVisible}
        onOk={handleCreate}
        onCancel={() => setCreateVisible(false)}
      >
        <Form form={form} layout="vertical" initialValues={{ year: 2026, month: 12, companyCode: '1000' }}>
          <Form.Item label="年度" name="year" rules={[{ required: true }]}>
            <InputNumber min={2020} max={2100} style={{ width: '100%' }} />
          </Form.Item>
          <Form.Item label="月份" name="month" rules={[{ required: true }]}>
            <InputNumber min={1} max={12} style={{ width: '100%' }} />
          </Form.Item>
          <Form.Item label="公司代码" name="companyCode">
            <Select options={[{ value: '1000', label: '1000 缺省公司' }]} />
          </Form.Item>
        </Form>
      </Modal>
    </div>
  );
}
