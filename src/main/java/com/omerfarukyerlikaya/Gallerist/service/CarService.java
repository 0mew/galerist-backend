package com.omerfarukyerlikaya.Gallerist.service;


import com.omerfarukyerlikaya.Gallerist.controller.request.CreateCarRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.Car;

public interface CarService {

     Car saveCar(CreateCarRequest createCarRequest);

}
