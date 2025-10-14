package com.omerfarukyerlikaya.Gallerist.repository;

import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.Optional;

@Repository
public interface GalleristRepository extends JpaRepository<GalleristEntity,Long> {

    Optional<GalleristEntity> findById(Long id);
}
