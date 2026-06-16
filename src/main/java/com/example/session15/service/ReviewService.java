package com.example.session15.service;

import com.example.session15.model.dto.request.ReviewRequest;
import com.example.session15.model.dto.response.ReviewResponse;

import java.util.List;

public interface ReviewService {
    ReviewResponse createReview(ReviewRequest reviewRequest,Long userId);
    List<ReviewResponse> getALlReview();
    boolean canReview(Long userId,Long productId);
    List<ReviewResponse> getALlReviewByProductId(Long productId);
}
