package com.omerfarukyerlikaya.Gallerist.repository;

import com.omerfarukyerlikaya.Gallerist.model.entity.CarEntity;
import org.mapstruct.ap.shaded.freemarker.core.OptInTemplateClassResolver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface CarRepository extends JpaRepository<CarEntity,Long> {

    Optional<CarEntity> findById(Long id);

}
