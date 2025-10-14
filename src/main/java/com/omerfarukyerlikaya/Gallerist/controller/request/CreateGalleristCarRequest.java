package com.omerfarukyerlikaya.Gallerist.controller.request;

import com.omerfarukyerlikaya.Gallerist.model.domain.Address;
import com.omerfarukyerlikaya.Gallerist.model.domain.Car;
import com.omerfarukyerlikaya.Gallerist.model.domain.Gallerist;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateGalleristCarRequest(
        @NotNull
        Long gallerisId,
        @NotNull
        Long carId
) {
}
