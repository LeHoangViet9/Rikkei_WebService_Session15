package com.example.session15.service;

import com.example.session15.model.dto.response.ReportResponse;

public interface ReportService {
    ReportResponse getRevenue(String type);
}
