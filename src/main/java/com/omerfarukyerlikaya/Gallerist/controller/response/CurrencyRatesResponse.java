package com.omerfarukyerlikaya.Gallerist.controller.response;

import lombok.Builder;

import java.util.List;

@Builder
public record CurrencyRatesResponse(
        Integer totalCount,
        List<CurrencyRatesItems> items

) {
}
