package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristInvalidException;

import java.io.Serial;

public class InvalidCredentialsException extends GalleristInvalidException {
    @Serial
    private static final long serialVersionUID= -456015530169185434L;

    public InvalidCredentialsException() {
        super("Incorrect username or password");
    }
}
