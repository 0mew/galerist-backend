package com.omerfarukyerlikaya.Gallerist.service;

import com.omerfarukyerlikaya.Gallerist.controller.request.CreateGalleristCarRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.GalleristCar;

public interface GalleristCarService {

    GalleristCar saveGalleristCar(CreateGalleristCarRequest createGalleristCarRequest);
}
