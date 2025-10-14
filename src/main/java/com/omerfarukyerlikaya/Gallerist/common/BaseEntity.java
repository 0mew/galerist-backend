package com.omerfarukyerlikaya.Gallerist.common;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
@MappedSuperclass
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_at")
    protected LocalDate createdAt;

    @Column(name = "updatd_at")
    protected  LocalDate updateAt;

    @PrePersist
    public void prePersist() {
        this.createdAt= LocalDate.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updateAt=LocalDate.now();
    }


}
