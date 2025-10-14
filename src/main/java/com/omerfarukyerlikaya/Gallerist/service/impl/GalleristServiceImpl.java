package com.omerfarukyerlikaya.Gallerist.service.impl;

import com.omerfarukyerlikaya.Gallerist.controller.request.CreateGalleristRequest;
import com.omerfarukyerlikaya.Gallerist.exception.AddressNotFoundException;
import com.omerfarukyerlikaya.Gallerist.mapper.GalleristEntityToGalleristMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.Gallerist;
import com.omerfarukyerlikaya.Gallerist.model.entity.AddressEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristEntity;
import com.omerfarukyerlikaya.Gallerist.repository.AddressRepository;
import com.omerfarukyerlikaya.Gallerist.repository.GalleristRepository;
import com.omerfarukyerlikaya.Gallerist.service.AddressService;
import com.omerfarukyerlikaya.Gallerist.service.GalleristService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor

public class GalleristServiceImpl implements GalleristService {

    private final AddressRepository addressRepository;
    private final GalleristRepository galleristRepository;
    private final GalleristEntityToGalleristMapper galleristEntityToGalleristMapper;


    @Override
    @Transactional
    public Gallerist saveGallerist(CreateGalleristRequest createGalleristRequest) {

        AddressEntity address =addressRepository.findById(createGalleristRequest.addressid())
                .orElseThrow(AddressNotFoundException::new);

        GalleristEntity galleristEntity= GalleristEntity.builder()
                .addressEntity(address)
                .lastName(createGalleristRequest.lastName())
                .firstName(createGalleristRequest.firstName())
                .build();

        galleristRepository.save(galleristEntity);



        return galleristEntityToGalleristMapper.map(galleristEntity);

    }

}
