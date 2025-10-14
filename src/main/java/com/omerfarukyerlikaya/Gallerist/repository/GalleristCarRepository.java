package com.omerfarukyerlikaya.Gallerist.repository;

import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristCarEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.SaledCarEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GalleristCarRepository extends JpaRepository<GalleristCarEntity,Long> {

    boolean existsByGallerist_IdAndCar_Id(Long gallerist, Long car);
}
