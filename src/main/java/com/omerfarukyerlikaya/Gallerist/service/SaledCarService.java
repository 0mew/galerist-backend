package com.omerfarukyerlikaya.Gallerist.service;

import com.omerfarukyerlikaya.Gallerist.controller.request.CreateSaledCarRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.SaledCar;

public interface SaledCarService {

    SaledCar buyCar(CreateSaledCarRequest createSaledCarRequest);
}
