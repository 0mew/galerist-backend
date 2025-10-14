package com.omerfarukyerlikaya.Gallerist.service;

import com.omerfarukyerlikaya.Gallerist.controller.request.CreateAddressRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.Address;

public interface AddressService {

      Address saveAddress(CreateAddressRequest createAddressRequest);
}
