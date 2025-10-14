package com.omerfarukyerlikaya.Gallerist.controller;


import com.omerfarukyerlikaya.Gallerist.common.response.BaseResponse;
import com.omerfarukyerlikaya.Gallerist.controller.request.LoginRequest;
import com.omerfarukyerlikaya.Gallerist.controller.request.RefreshTokenRequest;
import com.omerfarukyerlikaya.Gallerist.controller.request.SignupRequest;
import com.omerfarukyerlikaya.Gallerist.controller.response.AuthenticationResponse;
import com.omerfarukyerlikaya.Gallerist.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    private  final AuthService authService;

    @PostMapping("/register")
    public BaseResponse<AuthenticationResponse> register(@Valid @RequestBody final SignupRequest signupRequest){
        AuthenticationResponse response = authService.register(signupRequest);
        return BaseResponse.successOf(response);
    }

     @PostMapping("/login")
    public BaseResponse<AuthenticationResponse> login(@Valid @RequestBody final LoginRequest loginRequest){
        AuthenticationResponse response =authService.login(loginRequest);
        return BaseResponse.successOf(response);
     }

     @PostMapping("/refreshToken")
    public BaseResponse<AuthenticationResponse> refreshToken(@Valid @RequestBody final RefreshTokenRequest refreshTokenRequest){
         AuthenticationResponse response= authService.refreshToken(refreshTokenRequest);
         return BaseResponse.successOf(response);
     }


}
