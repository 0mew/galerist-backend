package com.omerfarukyerlikaya.Gallerist.controller.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.omerfarukyerlikaya.Gallerist.model.entity.AccountEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.AddressEntity;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateCustomerRequest(

        @NotNull
        String firstName,
        @NotNull
        String lastName,
        @NotNull
        String tckn,
        @NotNull
        @JsonFormat(pattern = "dd/MM/yyyy")
        LocalDate birthOfDate,
        @NotNull
        Long addressId,
        @NotNull
        Long accountId

) {
}
