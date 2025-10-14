package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristNotFoundException;

import java.io.Serial;

public class CustomerNotFoundException extends GalleristNotFoundException {
    @Serial
    private static final long serialVersionUID= 4674816158488025613L;

    public CustomerNotFoundException() {
        super("Customer not found");
    }
}
