package com.omerfarukyerlikaya.Gallerist.service;


import com.omerfarukyerlikaya.Gallerist.controller.request.CreateAccountRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.Account;

public interface AccountService {

    Account saveAccount(CreateAccountRequest createAccountRequest);
}
