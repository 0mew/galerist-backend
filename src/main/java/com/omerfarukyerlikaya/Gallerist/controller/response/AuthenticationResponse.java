package com.omerfarukyerlikaya.Gallerist.controller.response;

import com.omerfarukyerlikaya.Gallerist.model.domain.Address;
import com.omerfarukyerlikaya.Gallerist.model.enums.UserStatus;
import lombok.Builder;

import java.util.List;
import java.util.function.LongToIntFunction;

@Builder
public record  AuthenticationResponse(

   Long id,
   String username,
   List<String> roles,
   String firstName,
   String lastName,
   UserStatus status,
   String accessToken,
   String refreshToken

) {
}
