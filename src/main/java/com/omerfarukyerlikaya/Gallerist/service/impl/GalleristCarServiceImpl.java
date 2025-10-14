package com.omerfarukyerlikaya.Gallerist.service.impl;

import com.omerfarukyerlikaya.Gallerist.controller.request.CreateGalleristCarRequest;
import com.omerfarukyerlikaya.Gallerist.exception.CarNotFoundException;
import com.omerfarukyerlikaya.Gallerist.exception.GalleristNotFoundException;
import com.omerfarukyerlikaya.Gallerist.mapper.GalleristCarEntityToGalleristCarMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.GalleristCar;
import com.omerfarukyerlikaya.Gallerist.model.entity.CarEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristCarEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristEntity;
import com.omerfarukyerlikaya.Gallerist.repository.CarRepository;
import com.omerfarukyerlikaya.Gallerist.repository.GalleristCarRepository;
import com.omerfarukyerlikaya.Gallerist.repository.GalleristRepository;
import com.omerfarukyerlikaya.Gallerist.service.GalleristCarService;
import com.omerfarukyerlikaya.Gallerist.service.GalleristService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GalleristCarServiceImpl implements GalleristCarService {


    private final GalleristCarEntityToGalleristCarMapper carEntityToGalleristCarMapper;
    private final GalleristCarRepository galleristCarRepository;
    private final GalleristRepository galleristRepository;
    private final CarRepository carRepository;

    @Override
    public GalleristCar saveGalleristCar(CreateGalleristCarRequest createGalleristCarRequest){

        GalleristEntity galleristEntity= galleristRepository.findById(createGalleristCarRequest.gallerisId())
                .orElseThrow(GalleristNotFoundException::new);

        CarEntity carEntity = carRepository.findById(createGalleristCarRequest.carId())
                .orElseThrow(CarNotFoundException::new);


        GalleristCarEntity galleristCarEntity= GalleristCarEntity.builder()
                .car(carEntity)
                .gallerist(galleristEntity)
                .build();

        galleristCarRepository.save(galleristCarEntity);

        return carEntityToGalleristCarMapper.map(galleristCarEntity);


    }

}
