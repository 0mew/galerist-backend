package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristInvalidException;

import java.io.Serial;

public class InsufficientFundsException extends GalleristInvalidException {
    @Serial
    private static final long serialVersionUID= -1750858769397287260L;

    public InsufficientFundsException() {
        super("The customer does not have sufficient funds.");
    }
}
