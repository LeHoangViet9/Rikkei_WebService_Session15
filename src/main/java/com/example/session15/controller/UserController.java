package com.example.session15.controller;

import com.example.session15.comon.security.CustomUserDetail;
import com.example.session15.model.entity.Role;
import com.example.session15.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PutMapping("/{id}/role")
//    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<String> updateRole(@PathVariable Long id, @Valid @RequestBody Role role){
        userService.updateUserRole(id, role);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/my")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<String> getMyInfor(@AuthenticationPrincipal CustomUserDetail user){
        return ResponseEntity.ok().body(user.getUsername());
    }
}
