package com.omerfarukyerlikaya.Gallerist.mapper;

import com.omerfarukyerlikaya.Gallerist.common.BaseMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.Gallerist;
import com.omerfarukyerlikaya.Gallerist.model.domain.GalleristCar;
import com.omerfarukyerlikaya.Gallerist.model.entity.CarEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristCarEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristEntity;
import jakarta.validation.constraints.NotNull;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.math.BigDecimal;
import java.time.LocalDate;

@Mapper(componentModel = "spring",uses = {GalleristEntityToGalleristMapper.class,CarEntityToCarMapper.class})
public interface GalleristCarEntityToGalleristCarMapper extends BaseMapper<GalleristCar, GalleristCarEntity> {

    @Override
    @Mapping(source = "gallerist", target = "gallerist")
    @Mapping(source = "car",target = "car")
    GalleristCar map(GalleristCarEntity entity);

}
