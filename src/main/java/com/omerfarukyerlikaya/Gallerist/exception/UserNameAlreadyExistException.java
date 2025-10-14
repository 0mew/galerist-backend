package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristAlreadyExistException;

import java.io.Serial;

public class UserNameAlreadyExistException extends GalleristAlreadyExistException {
    @Serial
    private static final long serialVersionUID= -1290792129806360395L;

    public UserNameAlreadyExistException() {
        super("Username already exists");
    }
}
