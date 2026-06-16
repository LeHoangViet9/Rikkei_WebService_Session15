package com.example.session15.model.dto.response;

import com.example.session15.model.entity.Product;
import com.example.session15.model.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReviewResponse {
  private   Long id;
    private String customerEmail;
    private String productName;
    private int rating;
    private String comment;
    private LocalDateTime createdDate;
}
