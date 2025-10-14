package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristNotFoundException;

import java.io.Serial;

public class AccountNotFoundException extends GalleristNotFoundException {
    @Serial
    private static final long serialVersionUID= 2771757128621449346L;

    public AccountNotFoundException() {
        super("Account Not Found");
    }
}
