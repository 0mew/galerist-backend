package com.omerfarukyerlikaya.Gallerist.service;

import com.omerfarukyerlikaya.Gallerist.controller.request.CreateGalleristRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.Gallerist;

public interface GalleristService {

    Gallerist saveGallerist(CreateGalleristRequest createGalleristRequest);
}
