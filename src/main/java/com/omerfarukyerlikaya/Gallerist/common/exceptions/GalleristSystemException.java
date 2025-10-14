package com.omerfarukyerlikaya.Gallerist.common.exceptions;

import java.io.Serial;

public class GalleristSystemException extends RuntimeException {
    @Serial
    private static final long serialVersionUID= 8122585057805943954L;

    public GalleristSystemException(String message) {
        super(message);
    }
}
