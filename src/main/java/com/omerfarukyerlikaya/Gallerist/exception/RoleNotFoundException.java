package com.omerfarukyerlikaya.Gallerist.exception;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristNotFoundException;

import java.io.Serial;

public class RoleNotFoundException extends GalleristNotFoundException {
    @Serial
    private static final long serialVersionUID= -4944000928435318755L;

    public RoleNotFoundException() {
        super("Role not found");
    }
}
