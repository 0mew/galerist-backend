package com.omerfarukyerlikaya.Gallerist.mapper;

import com.omerfarukyerlikaya.Gallerist.common.BaseMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.Address;
import com.omerfarukyerlikaya.Gallerist.model.entity.AddressEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddressEntityToAddressMapper extends BaseMapper<Address, AddressEntity> {
}
