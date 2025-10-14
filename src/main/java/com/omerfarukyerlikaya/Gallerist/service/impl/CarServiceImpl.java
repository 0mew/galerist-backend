package com.omerfarukyerlikaya.Gallerist.service.impl;

import com.omerfarukyerlikaya.Gallerist.controller.request.CreateCarRequest;
import com.omerfarukyerlikaya.Gallerist.mapper.CarEntityToCarMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.Car;
import com.omerfarukyerlikaya.Gallerist.model.entity.CarEntity;
import com.omerfarukyerlikaya.Gallerist.model.enums.CurrencyType;
import com.omerfarukyerlikaya.Gallerist.repository.CarRepository;
import com.omerfarukyerlikaya.Gallerist.service.CarService;
import jakarta.transaction.Transactional;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {
    
     private final CarEntityToCarMapper carEntityToCarMapper;
     private final CarRepository carRepository;

    @Override
    @Transactional
    public Car saveCar(CreateCarRequest createCarRequest) {

        CarEntity car= buildCar(createCarRequest);
        carRepository.save(car);
        return carEntityToCarMapper.map(car);
    }

    public CarEntity buildCar(CreateCarRequest createCarRequest) {
        return CarEntity.builder()
                .plaka(createCarRequest.plaka())
                .brand(createCarRequest.brand())
                .model(createCarRequest.model())
                .productionYear(createCarRequest.productionYear())
                .price(createCarRequest.price())
                .currencyType(createCarRequest.currencyType())
                .damagePrice(createCarRequest.damagePrice())
                .carStatusType(createCarRequest.carStatusType())
                .build();


    }
}
