package com.example.session15.model.dto.response;

import com.example.session15.model.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    private Long id;

    private String phone;
    private String password;
    private String email;

    private String role;
}
