package com.example.session15.controller;

import com.example.session15.model.dto.response.ReportResponse;
import com.example.session15.model.entity.Order;
import com.example.session15.repository.OrderRepository;
import com.example.session15.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/reports")
public class ReportController {
    private final ReportService reportService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ReportResponse> getOrdersByType(@RequestParam String type){
        return ResponseEntity.ok(reportService.getRevenue(type));
    }
}
