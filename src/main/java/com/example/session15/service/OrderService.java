package com.example.session15.service;

import com.example.session15.model.dto.request.OrderCreateRequest;
import com.example.session15.model.dto.response.OrderResponse;
import com.example.session15.model.entity.OrderStatus;
import com.example.session15.model.entity.User;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(User user, OrderCreateRequest request);
    List<OrderResponse> getMyOrder(Long userId);
    List<OrderResponse> getAllOrders();
    void updateStatus(Long id, String status);


}
