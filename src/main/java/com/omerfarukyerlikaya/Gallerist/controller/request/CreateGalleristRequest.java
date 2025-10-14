package com.omerfarukyerlikaya.Gallerist.controller.request;

import com.omerfarukyerlikaya.Gallerist.model.domain.Address;
import com.omerfarukyerlikaya.Gallerist.model.entity.CarEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristEntity;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateGalleristRequest(

        @NotNull
        String firstName,
        @NotNull
        String lastName,
        Long addressid

) {
}
