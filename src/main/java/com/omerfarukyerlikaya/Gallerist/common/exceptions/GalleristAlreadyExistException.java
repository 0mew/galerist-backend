package com.omerfarukyerlikaya.Gallerist.common.exceptions;

import java.io.Serial;

public class GalleristAlreadyExistException extends RuntimeException {

    @Serial
    private static final long serialVersionUID= -3553125505202878815L;

    public GalleristAlreadyExistException(String message) {
        super(message);
    }
}
