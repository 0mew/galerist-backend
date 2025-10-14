package com.omerfarukyerlikaya.Gallerist.common.exceptions;

import java.io.Serial;

public class GalleristInvalidException extends RuntimeException {

    @Serial
    private static final long serialVersionUID =4160575601735105064L;

    public GalleristInvalidException(String message) {
        super(message);
    }
}
