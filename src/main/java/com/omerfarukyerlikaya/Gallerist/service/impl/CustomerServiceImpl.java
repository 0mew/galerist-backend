package com.omerfarukyerlikaya.Gallerist.service.impl;

import com.omerfarukyerlikaya.Gallerist.controller.request.CreateCustomerRequest;
import com.omerfarukyerlikaya.Gallerist.exception.AccountNotFoundException;
import com.omerfarukyerlikaya.Gallerist.exception.AddressNotFoundException;
import com.omerfarukyerlikaya.Gallerist.mapper.CustomerEntityToCustomerMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.Customer;
import com.omerfarukyerlikaya.Gallerist.model.entity.AccountEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.AddressEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.CustomerEntity;
import com.omerfarukyerlikaya.Gallerist.repository.AccountRepository;
import com.omerfarukyerlikaya.Gallerist.repository.AddressRepository;
import com.omerfarukyerlikaya.Gallerist.repository.CustomerRepository;
import com.omerfarukyerlikaya.Gallerist.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {


    private final CustomerEntityToCustomerMapper customerEntityToCustomerMapper;
    private final CustomerRepository customerRepository;
    private final AddressRepository addressRepository;
    private final AccountRepository accountRepository;

    @Override
    public Customer saveCustomer(CreateCustomerRequest createCustomerRequest) {

        AccountEntity account = accountRepository.findById(createCustomerRequest.accountId())
                .orElseThrow(AccountNotFoundException::new);

        AddressEntity address =addressRepository.findById(createCustomerRequest.addressId())
                .orElseThrow(AddressNotFoundException::new);

        CustomerEntity customerEntity =CustomerEntity.builder()
                .firstName(createCustomerRequest.firstName())
                .lastName(createCustomerRequest.lastName())
                .tckn(createCustomerRequest.tckn())
                .birthOfDate(createCustomerRequest.birthOfDate())
                .addressEntity(address)
                .accountEntity(account)
                .build();

        customerRepository.save(customerEntity);

        return customerEntityToCustomerMapper.map(customerEntity);
    }
}
