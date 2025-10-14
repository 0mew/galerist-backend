package com.omerfarukyerlikaya.Gallerist.service.impl;

import com.omerfarukyerlikaya.Gallerist.controller.request.LoginRequest;
import com.omerfarukyerlikaya.Gallerist.controller.request.RefreshTokenRequest;
import com.omerfarukyerlikaya.Gallerist.controller.request.SignupRequest;
import com.omerfarukyerlikaya.Gallerist.controller.response.AuthenticationResponse;
import com.omerfarukyerlikaya.Gallerist.exception.*;
import com.omerfarukyerlikaya.Gallerist.mapper.UserEntityToUserMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.User;
import com.omerfarukyerlikaya.Gallerist.model.entity.RefreshTokenEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.RoleEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.UserEntity;
import com.omerfarukyerlikaya.Gallerist.model.enums.UserStatus;
import com.omerfarukyerlikaya.Gallerist.repository.RefreshTokenRepository;
import com.omerfarukyerlikaya.Gallerist.repository.RoleRepository;
import com.omerfarukyerlikaya.Gallerist.repository.UserRepository;
import com.omerfarukyerlikaya.Gallerist.security.CustomUserDetails;
import com.omerfarukyerlikaya.Gallerist.security.JwtUtils;
import com.omerfarukyerlikaya.Gallerist.service.AuthService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final UserEntityToUserMapper userEntityToUserMapper;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${gallerist.security.jwt.refreshToken.expiration}")
    private int jwtRefreshTokenExpirationMs;




    @Override
    public AuthenticationResponse register(SignupRequest signupRequest) {
        if(userRepository.findByUsername(signupRequest.username()).isPresent()){
            throw new UserNameAlreadyExistException();
        }

        RoleEntity userRole = roleRepository.findByName("USER")
                .orElseThrow(RoleNotFoundException::new);

        UserEntity user = UserEntity.builder()
                .username(signupRequest.username())
                .password(passwordEncoder.encode(signupRequest.password()))
                .firstName(signupRequest.firstName())
                .lastName(signupRequest.lastName())
                .role(userRole)
                .status(UserStatus.ACTIVE)
                .build();

        UserEntity savedUser =userRepository.save(user);

        return AuthenticationResponse.builder()
                .id(savedUser.getId())
                .username(savedUser.getUsername())
                .roles(List.of(savedUser.getRole().getName()))
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .status(savedUser.getStatus())
                .build();



    }

    @Override
    public AuthenticationResponse login(LoginRequest loginRequest) {
        UserEntity userEntity = userRepository.findByUsername(loginRequest.username())
                .orElseThrow(AuthenticationFailedException::new);

        if(!passwordEncoder.matches(loginRequest.password(), userEntity.getPassword())){
            throw new AuthenticationFailedException();
        }
        CustomUserDetails userDetails =new CustomUserDetails(userEntity, userEntity.getPassword(),List.of(new SimpleGrantedAuthority(userEntity.getRole().getName())));
        Authentication authentication= new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
        String token=jwtUtils.generateJwtToken(authentication);

        RefreshTokenEntity refreshToken=refreshTokenRepository.save(createRefreshToken(userEntity));

        User user =userEntityToUserMapper.map(userEntity);
        return AuthenticationResponse.builder()
                .id(user.id())
                .username(user.username())
                .roles(List.of(user.role().getName()))
                .firstName(user.firstName())
                .lastName(user.lastName())
                .status(user.status())
                .accessToken(token)
                .refreshToken(refreshToken.getRefreshToken())
                .build();
    }

    @Override
    @Transactional
    public AuthenticationResponse refreshToken(RefreshTokenRequest refreshTokenRequest) {
        RefreshTokenEntity oldRefreshToken = refreshTokenRepository.findByRefreshToken(refreshTokenRequest.refreshToken())
                .orElseThrow(RefreshTokenNotFoundException::new);

        refreshTokenRepository.delete(oldRefreshToken);

        if(!isValidRefreshToken(oldRefreshToken.getExpiredDate())){
            throw new RefreshTokenExpiredException();
        }
        UserEntity userEntity=oldRefreshToken.getUser();

        CustomUserDetails userDetails =new CustomUserDetails(userEntity, userEntity.getPassword(),List.of(new SimpleGrantedAuthority(userEntity.getRole().getName())));

        Authentication authentication= new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());

        String accessToken = jwtUtils.generateJwtToken(authentication);
        RefreshTokenEntity newRefreshToken=refreshTokenRepository.save(createRefreshToken(userEntity));

        refreshTokenRepository.delete(oldRefreshToken);

        User user=userEntityToUserMapper.map(userEntity);

        return AuthenticationResponse.builder()
                .id(user.id())
                .username(user.username())
                .roles(List.of(user.role().getName()))
                .firstName(user.firstName())
                .lastName(user.lastName())
                .status(user.status())
                .accessToken(accessToken)
                .refreshToken(newRefreshToken.getRefreshToken())
                .build();
    }


    public boolean isValidRefreshToken(Date expiredDate){
        return new Date().before(expiredDate);
    }

    private RefreshTokenEntity createRefreshToken(UserEntity user){
        return RefreshTokenEntity.builder()
                .expiredDate(new Date(System.currentTimeMillis()+jwtRefreshTokenExpirationMs))
                .refreshToken(UUID.randomUUID().toString())
                .user(user).build();
    }





}
