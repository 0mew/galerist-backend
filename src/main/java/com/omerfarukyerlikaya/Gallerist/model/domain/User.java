package com.omerfarukyerlikaya.Gallerist.model.domain;

import com.omerfarukyerlikaya.Gallerist.model.entity.RoleEntity;
import com.omerfarukyerlikaya.Gallerist.model.enums.UserStatus;
import jakarta.persistence.*;
import lombok.Builder;

@Builder
public record User(

        Long id,
        String firstName,
        String lastName,
        String username,
        String password,
        RoleEntity role,
        UserStatus status


) {

    public User {
        if(status==null){
            status=UserStatus.ACTIVE;
        }
    }
}
