package com.vasspeter078.invoice_app_server.dto;

import com.vasspeter078.invoice_app_server.model.Role;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class UserDto {

    private Long id;

    private String name;

    private String username;

    private Date entryDate;

    private Set<Role> roles = new HashSet<>();

    public UserDto() {
    }

    public UserDto(Long id, String name, String username, Date entryDate, Set<Role> roles) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.entryDate = entryDate;
        this.roles = roles;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Date getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate = entryDate;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
