package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristInvalidException;

import java.io.Serial;

public class RefreshTokenExpiredException extends GalleristInvalidException {

    @Serial
    private static final long serialVersionUID=  3740447777540734868L;

    public RefreshTokenExpiredException() {
        super("The refresh token has expired.");
    }
}
