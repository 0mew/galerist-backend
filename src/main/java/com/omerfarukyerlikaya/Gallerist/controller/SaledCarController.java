package com.omerfarukyerlikaya.Gallerist.controller;

import com.omerfarukyerlikaya.Gallerist.common.response.BaseResponse;
import com.omerfarukyerlikaya.Gallerist.controller.request.CreateSaledCarRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.SaledCar;
import com.omerfarukyerlikaya.Gallerist.service.SaledCarService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class SaledCarController {

    private final SaledCarService saledCarService;

    @PostMapping("/save/SaledCar")
    public BaseResponse<SaledCar> buyCar(@Valid @RequestBody CreateSaledCarRequest createSaledCarRequest){

        SaledCar saledCar= saledCarService.buyCar(createSaledCarRequest);
        return BaseResponse.successOf(saledCar);
    }
}
