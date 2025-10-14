package com.omerfarukyerlikaya.Gallerist.model.entity;

import com.omerfarukyerlikaya.Gallerist.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "role")
public class RoleEntity extends BaseEntity {



    @Column(nullable = false,unique = true)
    private String name;

    @Column(length = 150)
    private String description;

}
