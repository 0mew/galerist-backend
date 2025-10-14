package com.omerfarukyerlikaya.Gallerist.controller.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CurrencyRatesItems(

        @JsonProperty("Tarih")
        String date,
        @JsonProperty("TP_DK_USD_A")
        String usd
) {
}
