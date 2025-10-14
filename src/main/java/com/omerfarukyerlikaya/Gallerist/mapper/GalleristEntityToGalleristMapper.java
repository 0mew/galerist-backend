package com.omerfarukyerlikaya.Gallerist.mapper;

import com.omerfarukyerlikaya.Gallerist.common.BaseMapper;
import com.omerfarukyerlikaya.Gallerist.common.response.BaseResponse;
import com.omerfarukyerlikaya.Gallerist.model.domain.Gallerist;
import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",uses = {AddressEntityToAddressMapper.class})
public interface GalleristEntityToGalleristMapper extends BaseMapper<Gallerist,GalleristEntity > {

    @Override
    @Mapping(source = "addressEntity", target = "address")
    Gallerist map(GalleristEntity entity);
}
