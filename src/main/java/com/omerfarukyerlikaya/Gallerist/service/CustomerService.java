package com.omerfarukyerlikaya.Gallerist.service;

import com.omerfarukyerlikaya.Gallerist.controller.request.CreateCustomerRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.Customer;

public interface CustomerService {

    Customer saveCustomer(CreateCustomerRequest createCustomerRequest);
}
