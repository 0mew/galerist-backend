package com.omerfarukyerlikaya.Gallerist.mapper;

import com.omerfarukyerlikaya.Gallerist.common.BaseMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.User;
import com.omerfarukyerlikaya.Gallerist.model.entity.UserEntity;
import org.mapstruct.Mapper;
import org.springframework.boot.autoconfigure.security.SecurityProperties;

@Mapper(componentModel = "spring")
public interface UserEntityToUserMapper extends BaseMapper<User, UserEntity> {

}
