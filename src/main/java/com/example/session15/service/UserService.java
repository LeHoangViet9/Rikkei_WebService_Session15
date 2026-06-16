package com.example.session15.service;

import com.example.session15.model.dto.request.UserLogin;
import com.example.session15.model.dto.request.UserRegister;
import com.example.session15.model.dto.response.TokenResponse;
import com.example.session15.model.entity.Role;
import com.example.session15.model.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;


public interface UserService {
    String register(UserRegister userRegister);
    ResponseEntity<?> login(UserLogin userLogin);
    void updateUserRole(Long userId, Role role);
}
