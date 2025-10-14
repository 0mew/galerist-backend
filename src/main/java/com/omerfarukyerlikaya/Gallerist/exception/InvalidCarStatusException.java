package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristInvalidException;

import java.io.Serial;

public class InvalidCarStatusException extends GalleristInvalidException {
    @Serial
    private static final long serialVersionUID= -9214724414914300229L;

    public InvalidCarStatusException() {
        super("The car cannot be sold because it appears to have been sold.");
    }
}
