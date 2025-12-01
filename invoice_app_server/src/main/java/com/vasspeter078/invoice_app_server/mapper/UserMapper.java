package com.vasspeter078.invoice_app_server.mapper;

import com.vasspeter078.invoice_app_server.dto.InvoiceDto;
import com.vasspeter078.invoice_app_server.dto.RegisterDto;
import com.vasspeter078.invoice_app_server.dto.UserDto;
import com.vasspeter078.invoice_app_server.model.Invoice;
import com.vasspeter078.invoice_app_server.model.Role;
import com.vasspeter078.invoice_app_server.model.User;
import com.vasspeter078.invoice_app_server.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class UserMapper {

    private RoleRepository roleRepository;

    @Autowired
    public UserMapper(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public User registerDtoToUserEntity(RegisterDto registerDto) {
        User user = new User();
        user.setName(registerDto.getName());
        user.setUsername(registerDto.getUsername());
        user.setPassword(registerDto.getPassword());
        user.setEntryDate(new Date());
        Role role = roleRepository.findByName(registerDto.getRole());
        user.getRoles().add(role);
        user.setLoginAttempts(0);
        return user;
    }

    public UserDto userToUserDto(User user) {
        if (user == null) {
            return null;
        }
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setUsername(user.getUsername());
        dto.setEntryDate(user.getEntryDate());
        dto.setRoles(user.getRoles());
        return dto;
    }

    public List<UserDto> userListToUserDtoList(List<User> users) {
        if (users == null) {
            return Collections.emptyList();
        }
        return users
                .stream()
                .map(user -> userToUserDto(user))
                .collect(Collectors.toList());
    }
}
