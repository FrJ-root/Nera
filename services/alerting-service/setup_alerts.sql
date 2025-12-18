-- Default Alert Rules for Nera
INSERT INTO alert_rules (id, company_id, name, condition_metric, condition_operator, condition_value, severity, enabled)
VALUES 
(gen_random_uuid(), '660e8400-e29b-41d4-a716-446655440000', 'High Power Usage', 'power_usage', '>', 500.0, 'WARNING', true),
(gen_random_uuid(), '660e8400-e29b-41d4-a716-446655440000', 'Critical Power Usage', 'power_usage', '>', 1000.0, 'CRITICAL', true),
(gen_random_uuid(), '660e8400-e29b-41d4-a716-446655440000', 'High CPU Usage', 'cpu_usage', '>', 80.0, 'WARNING', true),
(gen_random_uuid(), '660e8400-e29b-41d4-a716-446655440000', 'Critical CPU Usage', 'cpu_usage', '>', 95.0, 'CRITICAL', true),
(gen_random_uuid(), '660e8400-e29b-41d4-a716-446655440000', 'Low Threshold Test', 'power_usage', '>', 10.0, 'WARNING', true);
