package com.omerfarukyerlikaya.Gallerist.controller.request;

import com.omerfarukyerlikaya.Gallerist.model.enums.CarStatusType;
import com.omerfarukyerlikaya.Gallerist.model.enums.CurrencyType;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateCarRequest (
        @NotNull
        String plaka,

        @NotNull
        String brand,

        @NotNull
        String model,

        @NotNull
        Integer productionYear,

        @NotNull
        BigDecimal price,

        @NotNull
        CurrencyType currencyType,

        @NotNull
        BigDecimal damagePrice,


        CarStatusType carStatusType

){
}
