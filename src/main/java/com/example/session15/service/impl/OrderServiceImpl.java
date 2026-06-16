package com.example.session15.service.impl;

import com.example.session15.model.dto.request.OrderCreateRequest;
import com.example.session15.model.dto.request.OrderItemRequest;
import com.example.session15.model.dto.response.OrderItemResponse;
import com.example.session15.model.dto.response.OrderResponse;
import com.example.session15.model.entity.*;
import com.example.session15.repository.OrderRepository;
import com.example.session15.repository.ProductRepository;
import com.example.session15.repository.UserRepository;
import com.example.session15.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ObjectMapper objectMapper;
    private final ProductRepository productRepository;
    @Override
    public OrderResponse createOrder(User user, OrderCreateRequest request) {
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedDate(LocalDateTime.now());
        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal totalMoney=BigDecimal.ZERO;
        for(OrderItemRequest itr: request.getItems()){
            Product product=productRepository.findById(itr.getProductId()).orElseThrow(()->new RuntimeException("Product not found"));
            BigDecimal itemPrice = product.getPrice();
            BigDecimal quantity = BigDecimal.valueOf(itr.getQuantity());
            BigDecimal itemTotal = itemPrice.multiply(quantity);

            totalMoney = totalMoney.add(itemTotal);

            OrderItem item = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itr.getQuantity())
                    .priceBuy(itemPrice)
                    .build();

            orderItems.add(item);
        }
        order.setItems(orderItems);
        order.setTotalMoney(totalMoney);

        return convertToResponse(orderRepository.save(order));
    }

    private OrderResponse convertToResponse(Order order) {
        List<OrderItemResponse> itemResponses = order.getItems().stream()
                .map(item -> OrderItemResponse.builder()
                        .productName(item.getProduct().getName())
                        .quantity(item.getQuantity())
                        .priceBuy(item.getPriceBuy())
                        .build())
                .toList();


        return OrderResponse.builder()
                .id(order.getId())
                .customerName(order.getUser().getEmail())
                .createdDate(order.getCreatedDate())
                .status(order.getStatus().name())
                .totalMoney(order.getTotalMoney())
                .items(itemResponses)
                .build();
    }

    @Override
    public List<OrderResponse> getMyOrder(Long userId) {
        List<Order> orders = orderRepository.findByUserId(userId);
        return orders.stream().map(this::convertToResponse).toList();
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream().map(this::convertToResponse).toList();
    }

    @Override
    public void updateStatus(Long id, String status) {
        Order order = orderRepository.findById(id).orElseThrow(()->new RuntimeException("Order not found"));
        order.setStatus(OrderStatus.valueOf(status.toUpperCase()));
        orderRepository.save(order);

    }
}
