package com.omerfarukyerlikaya.Gallerist.model.domain;

import jakarta.validation.constraints.NotEmpty;

public record Address(

         String city,
         String district,
         String neighborhood,
         String street

) {
}
