package com.omerfarukyerlikaya.Gallerist.controller.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;


public record RefreshTokenRequest(


        @NotEmpty
        String refreshToken

) {
}
