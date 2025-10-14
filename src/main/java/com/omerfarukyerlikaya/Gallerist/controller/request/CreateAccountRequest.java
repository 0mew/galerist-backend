package com.omerfarukyerlikaya.Gallerist.controller.request;

import com.omerfarukyerlikaya.Gallerist.model.enums.CurrencyType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateAccountRequest(
        @NotNull
        String accountNo,
        @NotNull
        String iban,
        @NotNull
        BigDecimal amount,
        @NotNull(message = "The currency field cannot be left blank.")
        CurrencyType currencyType
) {
}
