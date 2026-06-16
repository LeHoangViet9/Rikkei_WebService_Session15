package com.example.session15.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ReportResponse {
    private String period;
    private BigDecimal totalRevenue;
    private Long totalOrders;
}
