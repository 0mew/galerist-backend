package com.omerfarukyerlikaya.Gallerist.repository;

import com.omerfarukyerlikaya.Gallerist.model.entity.SaledCarEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaledCarRepository extends JpaRepository<SaledCarEntity,Long> {
}
