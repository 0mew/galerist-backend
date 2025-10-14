package com.omerfarukyerlikaya.Gallerist.model.domain;

import com.omerfarukyerlikaya.Gallerist.model.entity.AddressEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.CarEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record GalleristCar(


        Gallerist gallerist,
        Car car
) {
}
