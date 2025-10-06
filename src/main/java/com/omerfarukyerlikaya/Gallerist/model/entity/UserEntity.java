package com.omerfarukyerlikaya.Gallerist.model.entity;

import com.fasterxml.jackson.databind.ser.Serializers;
import com.omerfarukyerlikaya.Gallerist.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name="user")
public class UserEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private  String password;
}
