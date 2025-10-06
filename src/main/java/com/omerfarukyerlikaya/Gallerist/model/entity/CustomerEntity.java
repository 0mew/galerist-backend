package com.omerfarukyerlikaya.Gallerist.model.entity;


import com.omerfarukyerlikaya.Gallerist.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name="customer")
public class CustomerEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "tckn")
    private String tckn;

    @Column(name = "birth_of_date")
    private LocalDate birthOfDate;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "address" , nullable = false)
    private AddressEntity addressEntity;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account",nullable = false)
    private AccountEntity accountEntity;

}
