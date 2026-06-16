package com.example.session15.comon.config;

import com.example.session15.comon.security.CustomUserDetail;
import com.example.session15.model.entity.User;
import com.example.session15.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user=userRepository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("Không tìm thấy email"));
        System.out.println("Debug Login: Đang load user: " + user.getEmail());
        System.out.println("Debug Login: Password trong DB là: " + user.getPassword());
        return new CustomUserDetail(user);
    }
}
