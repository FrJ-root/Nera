-- Create a default developer profile
INSERT INTO job_profiles (id, name, baseline_power_watts, expected_daily_kwh)
VALUES ('770e8400-e29b-41d4-a716-446655440001', 'Developer', 80.0, 0.6)
ON CONFLICT (id) DO NOTHING;

-- Create the device used by the agent
INSERT INTO devices (id, name, hostname, os_name, device_type, device_status, company_id, profile_id, created_at, updated_at)
VALUES ('550e8400-e29b-41d4-a716-446655440000', 'Agent-Dev-PC', 'DEV-HOST', 'Windows 10', 'LAPTOP', 'ACTIVE', '660e8400-e29b-41d4-a716-446655440000', '770e8400-e29b-41d4-a716-446655440001', NOW(), NOW())
ON CONFLICT (id) DO NOTHING;
