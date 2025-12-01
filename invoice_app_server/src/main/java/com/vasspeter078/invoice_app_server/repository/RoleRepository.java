package com.vasspeter078.invoice_app_server.repository;

import com.vasspeter078.invoice_app_server.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {

    public Role findByName(String name);

}
