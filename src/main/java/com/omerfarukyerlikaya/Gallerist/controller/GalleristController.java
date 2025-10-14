package com.omerfarukyerlikaya.Gallerist.controller;


import com.omerfarukyerlikaya.Gallerist.common.response.BaseResponse;
import com.omerfarukyerlikaya.Gallerist.controller.request.CreateGalleristRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.Gallerist;
import com.omerfarukyerlikaya.Gallerist.service.GalleristService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class GalleristController {


    private  final GalleristService galleristService;

    @PostMapping("/save/gallerist")
    public BaseResponse<Gallerist> saveGallerist(@Valid @RequestBody CreateGalleristRequest createGalleristRequest){
        Gallerist gallerist= galleristService.saveGallerist(createGalleristRequest);

        return BaseResponse.successOf(gallerist);
    }
}
