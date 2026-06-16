package com.example.session15.service.impl;

import com.example.session15.model.dto.response.ReportResponse;
import com.example.session15.repository.OrderRepository;
import com.example.session15.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {
    private final OrderRepository orderRepository;
    @Override
    public ReportResponse getRevenue(String type) {

        LocalDate now = LocalDate.now();
        BigDecimal total;
        String period;

        if ("month".equalsIgnoreCase(type)) {
            total = orderRepository.getRevenueByMonth(now.getMonthValue(), now.getYear());
            period = "Tháng " + now.getMonthValue() + "/" + now.getYear();
        } else {
            total = orderRepository.getRevenueByYear(now.getYear());
            period = "Năm " + now.getYear();
        }

        total = (total != null) ? total : BigDecimal.ZERO;

        return new ReportResponse(period, total, 0L);
    }
}
