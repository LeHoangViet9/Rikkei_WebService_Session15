package com.example.session15.controller;

import com.example.session15.model.dto.request.ReviewRequest;
import com.example.session15.model.dto.response.ReviewResponse;
import com.example.session15.model.entity.User;
import com.example.session15.repository.UserRepository;
import com.example.session15.service.ReviewService;
import com.example.session15.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/reviews")
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;
    private final UserRepository userRepository;
    @PostMapping
    public ResponseEntity<ReviewResponse> addReview(@RequestBody ReviewRequest req, Principal principal) {
        String email=principal.getName();
        User user = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("User not found"));
        return ResponseEntity.ok(reviewService.createReview(req, user.getId()));
    }

    @GetMapping("/{productId}/review")
    public ResponseEntity<List<ReviewResponse>> getReviews(@PathVariable Long productId) {
        return ResponseEntity.ok(reviewService.getALlReviewByProductId(productId));
    }
}
