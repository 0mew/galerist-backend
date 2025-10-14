package com.omerfarukyerlikaya.Gallerist.model.domain;

import com.omerfarukyerlikaya.Gallerist.model.entity.CarEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.CustomerEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristEntity;

public record SaledCar(
         Gallerist gallerist,
         Customer customer,
         Car car
) {
}
