package com.omerfarukyerlikaya.Gallerist.controller;

import com.omerfarukyerlikaya.Gallerist.common.response.BaseResponse;
import com.omerfarukyerlikaya.Gallerist.controller.request.CreateGalleristCarRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.Gallerist;
import com.omerfarukyerlikaya.Gallerist.model.domain.GalleristCar;
import com.omerfarukyerlikaya.Gallerist.service.GalleristCarService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class GalleristCarController {

    private final GalleristCarService galleristCarService;

    @PostMapping("/save/galleristCar")
    public BaseResponse<GalleristCar> saveGalleristCar(@Valid @RequestBody CreateGalleristCarRequest galleristCarRequest){
        GalleristCar galleristCar = galleristCarService.saveGalleristCar(galleristCarRequest);
        return BaseResponse.successOf(galleristCar);
    }


}
