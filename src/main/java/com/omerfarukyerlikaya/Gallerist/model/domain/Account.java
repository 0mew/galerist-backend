package com.omerfarukyerlikaya.Gallerist.model.domain;

import com.omerfarukyerlikaya.Gallerist.model.enums.CurrencyType;

import java.math.BigDecimal;

public record Account(

        String accountNo,
        String iban,
        BigDecimal amount,
        CurrencyType currencyType
) {

}
