package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristSystemException;

import java.io.Serial;

public class CurrencyRateFetchException extends GalleristSystemException {
    @Serial
    private static final long serialVersionUID= -8153274685089807271L;

    public CurrencyRateFetchException() {
        super("The exchange rate could not be obtained.");
    }
}
