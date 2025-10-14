package com.omerfarukyerlikaya.Gallerist.mapper;

import com.omerfarukyerlikaya.Gallerist.common.BaseMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.Car;
import com.omerfarukyerlikaya.Gallerist.model.entity.CarEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CarEntityToCarMapper extends BaseMapper<Car,CarEntity> {


}
