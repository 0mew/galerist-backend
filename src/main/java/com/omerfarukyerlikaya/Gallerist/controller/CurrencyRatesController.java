package com.omerfarukyerlikaya.Gallerist.controller;

import com.omerfarukyerlikaya.Gallerist.common.response.BaseResponse;
import com.omerfarukyerlikaya.Gallerist.controller.response.CurrencyRatesResponse;
import com.omerfarukyerlikaya.Gallerist.service.CurrencyRatesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class CurrencyRatesController {
    final private CurrencyRatesService currencyRatesService;

    @GetMapping("/currency-rates")
    public BaseResponse<CurrencyRatesResponse> getCurrencyRates(@RequestParam("startDate") String startDate,
                                                                @RequestParam("endDate") String endDate){

        CurrencyRatesResponse currencyRatesResponse=currencyRatesService.getCurrencyRates(startDate,endDate);
        return BaseResponse.successOf(currencyRatesResponse);
    }
}
