package com.omerfarukyerlikaya.Gallerist.service;

import com.omerfarukyerlikaya.Gallerist.controller.request.LoginRequest;
import com.omerfarukyerlikaya.Gallerist.controller.request.RefreshTokenRequest;
import com.omerfarukyerlikaya.Gallerist.controller.request.SignupRequest;
import com.omerfarukyerlikaya.Gallerist.controller.response.AuthenticationResponse;

public interface AuthService {

    AuthenticationResponse register(SignupRequest signupRequest);

    AuthenticationResponse login(LoginRequest loginRequest);

    AuthenticationResponse refreshToken(RefreshTokenRequest refreshTokenRequest);

}
