package com.omerfarukyerlikaya.Gallerist.controller;

import com.omerfarukyerlikaya.Gallerist.common.response.BaseResponse;
import com.omerfarukyerlikaya.Gallerist.controller.request.CreateAccountRequest;
import com.omerfarukyerlikaya.Gallerist.model.domain.Account;
import com.omerfarukyerlikaya.Gallerist.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class AccountController {


    private final AccountService accountService;

    @PostMapping("/save/account")
    public BaseResponse<Account> saveAccount(@Valid @RequestBody CreateAccountRequest createAccountRequest){
        Account accountResponse= accountService.saveAccount(createAccountRequest);
        return BaseResponse.successOf(accountResponse);
    }
}
