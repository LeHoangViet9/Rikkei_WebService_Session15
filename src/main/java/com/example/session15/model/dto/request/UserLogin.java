package com.example.session15.model.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserLogin {
    @NotBlank(message = "Không được để trống")
    @Email(message = "Email không đúng đinh dạng")
    private String email;
    @NotBlank(message = "Không được để trống")
    private String password;
}
