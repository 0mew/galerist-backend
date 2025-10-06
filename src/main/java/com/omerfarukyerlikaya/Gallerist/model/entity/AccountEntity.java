package com.omerfarukyerlikaya.Gallerist.model.entity;

import com.omerfarukyerlikaya.Gallerist.common.BaseEntity;
import com.omerfarukyerlikaya.Gallerist.model.enums.CurrencyType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;


@Builder
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "account")
public class AccountEntity extends BaseEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "account_no")
    private String accountNo;
    @Column(name = "iban")
    private String iban;
    @Column(name = "amount")
    private BigDecimal amount;
    @Column(name = "currency_type")
    @Enumerated(EnumType.STRING)
    private CurrencyType currencyType;
}
