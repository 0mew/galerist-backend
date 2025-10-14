package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristInvalidException;

import java.io.Serial;

public class CarOwnershipException extends GalleristInvalidException {
    @Serial
    private static final long serialVersionUID= -5516457337638340363L;

    public CarOwnershipException(Long Id) {
        super("The vehicle to be sold does not belong to the dealer with the ID");
    }
}
