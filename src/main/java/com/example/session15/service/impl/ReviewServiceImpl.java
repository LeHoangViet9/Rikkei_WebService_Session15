package com.example.session15.service.impl;

import com.example.session15.model.dto.request.ReviewRequest;
import com.example.session15.model.dto.response.ReviewResponse;
import com.example.session15.model.entity.Product;
import com.example.session15.model.entity.Review;
import com.example.session15.model.entity.User;
import com.example.session15.repository.OrderRepository;
import com.example.session15.repository.ProductRepository;
import com.example.session15.repository.ReviewRepository;
import com.example.session15.repository.UserRepository;
import com.example.session15.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {
    private final ReviewRepository reviewRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    public ReviewResponse createReview(ReviewRequest reviewRequest,Long userId) {
        if(!canReview(userId,reviewRequest.getProductId())) {
            throw new RuntimeException("Bạn không thể đánh giá");

        }
        User user=userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
        Product product=productRepository.findById(reviewRequest.getProductId()).orElseThrow(()->new RuntimeException("Product not found"));

        Review review=Review.builder()
                .user(user)
                .product(product)
                .createdDate(LocalDateTime.now())
                .rating(reviewRequest.getRating())
                .comment(reviewRequest.getComment())
                .build();
        Review savedReview = reviewRepository.save(review);
        return new ReviewResponse(
                savedReview.getId(),
                user.getEmail(),
                product.getName(),
                savedReview.getRating(),
                savedReview.getComment(),
                savedReview.getCreatedDate()
        );
    }

    @Override
    public List<ReviewResponse> getALlReview() {
        List<Review> reviews=reviewRepository.findAll();
        return reviews.stream().map(this::convertToResponse).toList();
    }

    @Override
    public boolean canReview(Long userId, Long productId) {
        return orderRepository.existsByUserIdAndProductId(userId, productId);
    }

    @Override
    public List<ReviewResponse> getALlReviewByProductId(Long productId) {
        Product product=productRepository.findById(productId).orElseThrow(()->new RuntimeException("Product not found"));
        List<Review> reviews=reviewRepository.findAllByProductId(productId);
        return reviews.stream().map(this::convertToResponse).toList();
    }

    private ReviewResponse convertToResponse(Review review) {
        return new ReviewResponse(
                review.getId(),
                review.getUser().getEmail(),
                review.getProduct().getName(),
                review.getRating(),
                review.getComment(),
                review.getCreatedDate()
        );
    }
}
