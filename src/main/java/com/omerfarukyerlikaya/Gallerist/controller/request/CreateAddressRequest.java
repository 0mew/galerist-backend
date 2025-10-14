package com.omerfarukyerlikaya.Gallerist.controller.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record CreateAddressRequest(

        @NotNull
        String city,
        @NotNull
        String district,
        @NotNull
        String neighborhood,
        @NotNull
        String street

) {
}
