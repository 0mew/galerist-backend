package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristInvalidException;

import java.io.Serial;

public class TokenExpiredException extends GalleristInvalidException {

    @Serial
    private static final long serialVersionUID= 3216644934402907071L;

    public TokenExpiredException() {
        super("The token has expired.");
    }
}
