package com.omerfarukyerlikaya.Gallerist.mapper;

import com.omerfarukyerlikaya.Gallerist.common.BaseMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.Gallerist;
import com.omerfarukyerlikaya.Gallerist.model.domain.SaledCar;
import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.SaledCarEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",uses = {GalleristEntityToGalleristMapper.class,CustomerEntityToCustomerMapper.class,CarEntityToCarMapper.class})
public interface SaledCarEntityToSaledCarMapper extends BaseMapper<SaledCar, SaledCarEntity> {

    @Override
    @Mapping(source = "galleristEntity", target = "gallerist")
    @Mapping(source = "customerEntity",target = "customer")
    @Mapping(source = "carEntity",target = "car")
    SaledCar map(SaledCarEntity entity);
}
