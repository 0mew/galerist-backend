package com.omerfarukyerlikaya.Gallerist.model.domain;

import com.omerfarukyerlikaya.Gallerist.model.enums.CarStatusType;
import com.omerfarukyerlikaya.Gallerist.model.enums.CurrencyType;

import java.math.BigDecimal;

public record Car(
        String plaka,
        String brand,
        String model,
        Integer productionYear,
        BigDecimal price,
        CurrencyType currencyType,
        BigDecimal damagePrice,
        CarStatusType carStatusType
) {
    public Car {
        if(currencyType == null )
        {
            currencyType=CurrencyType.TL;

        }
        if(carStatusType== null){
            carStatusType=CarStatusType.SALABLE;
        }

    }
}
