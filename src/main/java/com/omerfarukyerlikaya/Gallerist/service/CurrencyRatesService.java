package com.omerfarukyerlikaya.Gallerist.service;

import com.omerfarukyerlikaya.Gallerist.controller.response.CurrencyRatesResponse;

public interface CurrencyRatesService {

    CurrencyRatesResponse getCurrencyRates(String startDate , String endDate);
}
