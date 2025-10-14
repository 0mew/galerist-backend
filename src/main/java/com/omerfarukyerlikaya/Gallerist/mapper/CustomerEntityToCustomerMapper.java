package com.omerfarukyerlikaya.Gallerist.mapper;

import com.omerfarukyerlikaya.Gallerist.common.BaseMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.Customer;
import com.omerfarukyerlikaya.Gallerist.model.domain.Gallerist;
import com.omerfarukyerlikaya.Gallerist.model.entity.CustomerEntity;
import com.omerfarukyerlikaya.Gallerist.model.entity.GalleristEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",uses = {AddressEntityToAddressMapper.class,AccountEntityToAccountMapper.class})
public interface CustomerEntityToCustomerMapper extends BaseMapper<Customer, CustomerEntity> {

    @Override
    @Mapping(source = "addressEntity", target = "address")
    @Mapping(source = "accountEntity",target = "account")
    Customer map(CustomerEntity entity);


}
