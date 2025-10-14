package com.omerfarukyerlikaya.Gallerist.exception;

import java.io.Serial;

public class GalleristNotFoundException extends com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristNotFoundException {
    @Serial
    private static final long serialVersionUID= -4842408236060304167L;

    public GalleristNotFoundException() {
        super("Gallerist Not Found");
    }
}
