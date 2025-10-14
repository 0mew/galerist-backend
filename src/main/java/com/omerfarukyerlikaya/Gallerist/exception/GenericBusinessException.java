package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristSystemException;

import java.io.Serial;

public class GenericBusinessException extends GalleristSystemException {
    @Serial
    private static final long serialVersionUID= -3215551807229960240L;

    public GenericBusinessException() {
        super("A general error has occurred.");
    }
}
