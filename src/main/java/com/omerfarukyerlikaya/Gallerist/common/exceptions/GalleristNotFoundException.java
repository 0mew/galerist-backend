package com.omerfarukyerlikaya.Gallerist.common.exceptions;

import java.io.Serial;

public class GalleristNotFoundException extends RuntimeException {

    @Serial
    private static final long  serialVersionUID= 8585691443843763716L;

    public GalleristNotFoundException(String message) {
        super(message);
    }
}
