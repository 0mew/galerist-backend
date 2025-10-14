package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristNotFoundException;

import java.io.Serial;

public class AddressNotFoundException extends GalleristNotFoundException {
    @Serial
    private static final long serialVersionUID= -8703797560115008005L;

    public AddressNotFoundException() {
        super("Address not found");
    }
}
