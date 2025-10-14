package com.omerfarukyerlikaya.Gallerist.service.impl;

import com.omerfarukyerlikaya.Gallerist.controller.request.CreateAddressRequest;
import com.omerfarukyerlikaya.Gallerist.mapper.AddressEntityToAddressMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.Address;
import com.omerfarukyerlikaya.Gallerist.model.entity.AddressEntity;
import com.omerfarukyerlikaya.Gallerist.repository.AddressRepository;
import com.omerfarukyerlikaya.Gallerist.service.AddressService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final AddressEntityToAddressMapper addressEntityToAddressMapper;


    @Override
    @Transactional
    public Address saveAddress(CreateAddressRequest createAddressRequest) {


        AddressEntity addressEntity = addressBuild(createAddressRequest);
        addressRepository.save(addressEntity);
        return addressEntityToAddressMapper.map(addressEntity);
    }


    private AddressEntity addressBuild(CreateAddressRequest createAddressRequest){

        return AddressEntity.builder()
                .city(createAddressRequest.city())
                .district(createAddressRequest.district())
                .neighborhood(createAddressRequest.neighborhood())
                .street(createAddressRequest.street())
                .build();
    }

}
