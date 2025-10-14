package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristNotFoundException;

import java.io.Serial;

public class CarNotFoundException extends GalleristNotFoundException {

    @Serial
    private static final long serialVersionUID= 5846182162634259913L;

    public CarNotFoundException() {
        super("Car Not Found");
    }
}
