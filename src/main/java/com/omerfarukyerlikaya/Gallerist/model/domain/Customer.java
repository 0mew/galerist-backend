package com.omerfarukyerlikaya.Gallerist.model.domain;

import com.omerfarukyerlikaya.Gallerist.model.entity.AccountEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.AddressEntity;
import jakarta.persistence.*;

import java.time.LocalDate;

public record Customer(

         String firstName,
         String lastName,
         String tckn,
         LocalDate birthOfDate,
         Address address,
         Account account
) {
}
