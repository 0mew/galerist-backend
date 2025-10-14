package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristNotFoundException;

import java.io.Serial;

public class RefreshTokenNotFoundException extends GalleristNotFoundException {

    @Serial
    private static final long serialVersionUID= -9201947744161439913L;

    public RefreshTokenNotFoundException() {
        super("Refresh token not found");
    }
}
