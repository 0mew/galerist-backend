package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristInvalidException;

import java.io.Serial;

public class CarAlreadySoldException extends GalleristInvalidException {
    @Serial
    private static final long serialVersionUID= 5907251042083235148L;

    public CarAlreadySoldException(Long Id) {
        super("This car has already been sold, ID");
    }
}
