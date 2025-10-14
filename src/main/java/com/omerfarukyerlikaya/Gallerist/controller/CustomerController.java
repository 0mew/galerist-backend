package com.omerfarukyerlikaya.Gallerist.controller;

import com.omerfarukyerlikaya.Gallerist.common.response.BaseResponse;
import com.omerfarukyerlikaya.Gallerist.controller.request.CreateCustomerRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.Customer;
import com.omerfarukyerlikaya.Gallerist.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class CustomerController {

    private  final CustomerService customerService;

    @PostMapping("/save/customer")
    public BaseResponse<Customer> saveCustomer(@Valid @RequestBody CreateCustomerRequest createCustomerRequest){
        Customer customer=customerService.saveCustomer(createCustomerRequest);
        return BaseResponse.successOf(customer);
    }
}
