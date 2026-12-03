'use client';

import { useState } from 'react';
import {
  Card, Button, Form, InputNumber, Input, message, Descriptions, Space,
} from 'antd';
import { CalculatorOutlined } from '@ant-design/icons';
import { costingApi } from '@/lib/api/engine';

interface RollupResult {
  estimateNumber: string;
}

export default function CostingPage() {
  const [rolling, setRolling] = useState(false);
  const [estimateNumber, setEstimateNumber] = useState<string | null>(null);
  const [form] = Form.useForm();

  const handleRollup = async () => {
    const values = await form.validateFields();
    setRolling(true);
    try {
      const res = await costingApi.rollup({
        tenantId: 1,
        materialId: values.materialId,
        materialCode: values.materialCode,
        plantCode: values.plantCode,
        quantity: values.quantity,
        costVersion: values.costVersion,
      });
      setEstimateNumber(res.data);
      message.success(`成本滚算完成,估算号: ${res.data}`);
    } catch {
      message.error('滚算失败(检查 BOM/工艺/价格主数据)');
    } finally {
      setRolling(false);
    }
  };

  return (
    <div style={{ padding: 24 }}>
      <Card title="成本滚算 (E2 三层滚算引擎:材料/工时/归集)">
        <Form form={form} layout="inline" initialValues={{ quantity: 1, costVersion: 'PP01' }}>
          <Form.Item label="产品物料 ID" name="materialId" rules={[{ required: true }]}>
            <InputNumber min={1} style={{ width: 120 }} />
          </Form.Item>
          <Form.Item label="物料编码" name="materialCode">
            <Input style={{ width: 120 }} placeholder="可选" />
          </Form.Item>
          <Form.Item label="工厂" name="plantCode">
            <Input style={{ width: 80 }} placeholder="1000" />
          </Form.Item>
          <Form.Item label="数量" name="quantity" rules={[{ required: true }]}>
            <InputNumber min={1} style={{ width: 100 }} />
          </Form.Item>
          <Form.Item label="版本" name="costVersion">
            <Input style={{ width: 100 }} />
          </Form.Item>
          <Form.Item>
            <Button
              type="primary"
              icon={<CalculatorOutlined />}
              loading={rolling}
              onClick={handleRollup}
            >
              执行滚算并发布
            </Button>
          </Form.Item>
        </Form>

        {estimateNumber && (
          <Descriptions bordered column={1} size="small" style={{ marginTop: 24, maxWidth: 500 }}>
            <Descriptions.Item label="估算号">{estimateNumber}</Descriptions.Item>
            <Descriptions.Item label="状态">已发布 (04)——CostEstimateReleased 事件已外化</Descriptions.Item>
          </Descriptions>
        )}
      </Card>

      <Card title="滚算链路" style={{ marginTop: 16 }}>
        <Space direction="vertical">
          <div>1. BOM 展开:ProductionBomFacade → BomExplosionService(虚拟件穿透/替代择优/废品放大)</div>
          <div>2. 取价:SupplyPriceFacade → MmMaterialValuation(S 标准价/V 移动平均)</div>
          <div>3. 工时:ProRouting 四费率(人工/机器/变动制费/固定制费)× 标准工时</div>
          <div>4. 归集:材料/人工/制费三元 → CoCostEstimate(01→02→04 发布)→ OrgMind 单位成本趋势</div>
        </Space>
      </Card>
    </div>
  );
}
