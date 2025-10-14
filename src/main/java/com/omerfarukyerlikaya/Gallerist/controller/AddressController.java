package com.omerfarukyerlikaya.Gallerist.controller;

import com.omerfarukyerlikaya.Gallerist.common.response.BaseResponse;
import com.omerfarukyerlikaya.Gallerist.controller.request.CreateAddressRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.Address;
import com.omerfarukyerlikaya.Gallerist.service.AddressService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class AddressController {

    private final AddressService addressService;

    @PostMapping("/save/address")
    public BaseResponse<Address> saveAddress(@Valid @RequestBody CreateAddressRequest createAddressRequest){
        Address addressResponse= addressService.saveAddress(createAddressRequest);
        return BaseResponse.successOf(addressResponse);


    }
}
