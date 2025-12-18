package com.nera.ai.tools;

import jakarta.enterprise.context.ApplicationScoped;
import dev.langchain4j.agent.tool.Tool;
import java.sql.PreparedStatement;
import jakarta.inject.Inject;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;

@ApplicationScoped
public class ConsumptionTool {

    @Inject
    DataSource dataSource;

    @Tool("Get the total power consumption for a specific device ID")
    public double getDeviceConsumption(String deviceId) {
        String sql = "SELECT SUM(power_usage_watts) FROM consumption_records WHERE device_id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, deviceId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        } catch (Exception e) {
            return -1.0;
        }
        return 0.0;
    }

    @Tool("Get the list of devices causing anomalies today")
    public String getAnomalousDevices() {
        return "Device-A, Device-B";
    }
}