package com.omerfarukyerlikaya.Gallerist.controller.request;

import com.omerfarukyerlikaya.Gallerist.model.entity.CarEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

public record CreateSaledCarRequest(
        @NotNull
        Long galleristId,
        @NotNull
        Long customerId,
        @NotNull
        Long carId





) {
}
