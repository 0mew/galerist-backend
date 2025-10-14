package com.omerfarukyerlikaya.Gallerist.controller;

import com.fasterxml.jackson.databind.ser.Serializers;
import com.omerfarukyerlikaya.Gallerist.common.response.BaseResponse;
import com.omerfarukyerlikaya.Gallerist.controller.request.CreateCarRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.Car;
import com.omerfarukyerlikaya.Gallerist.service.CarService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class CarController {

    private final CarService carService;

    @PostMapping("/save/car")
    public BaseResponse<Car> saveCar(@Valid @RequestBody CreateCarRequest createCarRequest) {

        Car carresponse = carService.saveCar(createCarRequest);
        return BaseResponse.successOf(carresponse);
    }

}
