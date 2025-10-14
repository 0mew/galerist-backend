package com.omerfarukyerlikaya.Gallerist.service.impl;

import com.omerfarukyerlikaya.Gallerist.controller.request.CreateAccountRequest;
import com.omerfarukyerlikaya.Gallerist.mapper.AccountEntityToAccountMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.Account;
import com.omerfarukyerlikaya.Gallerist.model.entity.AccountEntity;
import com.omerfarukyerlikaya.Gallerist.repository.AccountRepository;
import com.omerfarukyerlikaya.Gallerist.service.AccountService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final AccountEntityToAccountMapper accountEntityToAccountMapper;


    @Override
    @Transactional
    public Account saveAccount(CreateAccountRequest createAccountRequest) {
        AccountEntity accountEntity=accountBuild(createAccountRequest);
        accountRepository.save(accountEntity);

        return accountEntityToAccountMapper.map(accountEntity);
    }

    private AccountEntity accountBuild(CreateAccountRequest createAccountRequest){

        return AccountEntity.builder()
                .accountNo(createAccountRequest.accountNo())
                .amount(createAccountRequest.amount())
                .currencyType(createAccountRequest.currencyType())
                .iban(createAccountRequest.iban())
                .build();

    }

}
