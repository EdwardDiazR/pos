package com.cafeteria.pos.modules.users.entity;

import java.time.LocalDate;
import java.util.List;

public class User {
    private Long id;
    private String password;
    private String name;
    private LocalDate createdAt;
    private LocalDate lastTimeLoggedIn;
    private Boolean isActive;
    private List<UserRole> roles;

    private Long tenantId;
}
