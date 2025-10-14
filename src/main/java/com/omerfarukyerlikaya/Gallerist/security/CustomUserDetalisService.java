package com.omerfarukyerlikaya.Gallerist.security;

import com.omerfarukyerlikaya.Gallerist.model.entity.UserEntity;
import com.omerfarukyerlikaya.Gallerist.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetalisService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) {
        UserEntity user=userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Kullanıcı bulunamadı: "+username));

        //String RolePrefix= "ROLE_"+user.getRole().getName();

        return new CustomUserDetails(user,
                user.getPassword(),
                List.of(new SimpleGrantedAuthority(user.getRole().getName())));

    }
}
