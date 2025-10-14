package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristAlreadyExistException;

import java.io.Serial;

public class AuthenticationFailedException extends GalleristAlreadyExistException {
    @Serial
    private static final long serialVersionUID= -3577714227451435230L;

    public AuthenticationFailedException() {
        super("Invalid username or password");
    }
}
