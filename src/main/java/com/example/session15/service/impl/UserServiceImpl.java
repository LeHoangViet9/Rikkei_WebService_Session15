package com.example.session15.service.impl;

import com.example.session15.comon.security.JwtTokenProvider;
import com.example.session15.model.dto.request.UserLogin;
import com.example.session15.model.dto.request.UserRegister;
import com.example.session15.model.dto.response.TokenResponse;
import com.example.session15.model.entity.Role;
import com.example.session15.model.entity.User;
import com.example.session15.repository.UserRepository;
import com.example.session15.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    @Override
    public String register(UserRegister userRegister) {
        if (userRepository.existsByEmail(userRegister.getEmail())) {
            throw new RuntimeException("Email đã tồn tại");
        }
        if(userRepository.existsByPhone(userRegister.getPhone())){
            throw new RuntimeException("Phone is existed");
        }

        User user = new User();
        user.setEmail(userRegister.getEmail());
        user.setPhone(userRegister.getPhone());
        user.setPassword(passwordEncoder.encode(userRegister.getPassword()));
        user.setRole(Role.CUSTOMER);
        userRepository.save(user);
        return "Đăng kí tài khoản thành công";
    }


    @Override
    public ResponseEntity<?> login(UserLogin userLogin) {
        User user = userRepository.findByEmail(userLogin.getEmail()).orElse(null);
        System.out.println("Pass nhập vào: " + userLogin.getPassword());
        System.out.println("Pass trong DB: " + user.getPassword());
        System.out.println("Kết quả khớp: " + passwordEncoder.matches(userLogin.getPassword(), user.getPassword()));
        if(user == null || !passwordEncoder.matches(userLogin.getPassword(), user.getPassword())) {
            return new ResponseEntity<>("Username or password is wrong", HttpStatus.BAD_REQUEST);
        }

        String accessToken=tokenProvider.generateToken(userLogin.getEmail());
        String refreshToken=tokenProvider.generateToken(userLogin.getEmail());

        return new ResponseEntity<>(new  TokenResponse(accessToken,refreshToken),HttpStatus.OK);
    }

    @Override
    public void updateUserRole(Long userId, Role role) {
        User user=userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
        user.setRole(role);
        userRepository.save(user);
    }
}

