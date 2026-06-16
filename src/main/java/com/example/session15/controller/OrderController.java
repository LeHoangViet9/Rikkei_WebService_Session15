package com.example.session15.controller;

import com.example.session15.comon.security.CustomUserDetail;
import com.example.session15.model.dto.request.OrderCreateRequest;
import com.example.session15.model.dto.response.OrderResponse;
import com.example.session15.model.entity.User;
import com.example.session15.repository.UserRepository;
import com.example.session15.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final UserRepository userRepository;


    @PostMapping
    @PreAuthorize("hasAnyRole('CUSTOMER')")
    public ResponseEntity<OrderResponse> createOrder(
            @AuthenticationPrincipal CustomUserDetail principal,
            @Valid @RequestBody OrderCreateRequest request) {

//        User user = userRepository.findById(2L)
//                .orElseThrow(() -> new RuntimeException("Chưa có user nào trong database để đặt hàng!"));

        return ResponseEntity.ok(orderService.createOrder(principal.getUser(), request));
    }

    @GetMapping("/my")
    @PreAuthorize("hasAnyRole('CUSTOMER')")
    public ResponseEntity<List<OrderResponse>> getMyOrders(
            @AuthenticationPrincipal CustomUserDetail principal) {
        if (principal == null) {
            throw new RuntimeException("Bạn chưa đăng nhập!");
        }
        return ResponseEntity.ok(orderService.getMyOrder(principal.getId()));
    }

    @GetMapping
    @PreAuthorize("hasRole('STAFF') or hasRole('ADMIN')")
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('STAFF') or hasRole('ADMIN')")
    public ResponseEntity<String> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        orderService.updateStatus(id, status);
        return ResponseEntity.ok("Cập nhật trạng thái đơn hàng thành công.");
    }
}