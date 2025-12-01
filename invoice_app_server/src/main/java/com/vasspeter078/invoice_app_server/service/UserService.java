package com.vasspeter078.invoice_app_server.service;

import com.vasspeter078.invoice_app_server.dto.LoginDto;
import com.vasspeter078.invoice_app_server.dto.RegisterDto;
import com.vasspeter078.invoice_app_server.dto.UserDto;
import com.vasspeter078.invoice_app_server.exception.InvalidPasswordException;
import com.vasspeter078.invoice_app_server.exception.InvalidUsernameException;
import com.vasspeter078.invoice_app_server.exception.UserNotFoundException;
import com.vasspeter078.invoice_app_server.exception.UsernameAlreadyExistsException;
import com.vasspeter078.invoice_app_server.mapper.UserMapper;
import com.vasspeter078.invoice_app_server.model.Role;
import com.vasspeter078.invoice_app_server.model.User;
import com.vasspeter078.invoice_app_server.repository.RoleRepository;
import com.vasspeter078.invoice_app_server.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserService {

    private UserRepository userRepository;

    private RoleRepository roleRepository;

    private JwtService jwtService;

    private CaptchaService captchaService;

    private PasswordEncoder passwordEncoder;

    private UserMapper userMapper;

    @Autowired
    public UserService(UserRepository userRepository, RoleRepository roleRepository, JwtService jwtService, CaptchaService captchaService, PasswordEncoder passwordEncoder, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.jwtService = jwtService;
        this.captchaService = captchaService;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    public void register(RegisterDto registerDto) {
        if (userRepository.existsByUsername(registerDto.getUsername())) {
            throw new UsernameAlreadyExistsException(registerDto.getUsername());
        }
        User user = this.userMapper.registerDtoToUserEntity(registerDto);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    public String login(LoginDto loginDto) {
        Optional<User> userOptional = userRepository.findByUsername(loginDto.getUsername());
        if(userOptional.isEmpty()) {
            throw new InvalidUsernameException(loginDto.getUsername());
        }
        if (userOptional.get().getLoginAttempts() >= 3) {
            if (loginDto.getCaptchaToken() == null || !captchaService.verify(loginDto.getCaptchaToken())) {
                throw new RuntimeException("Captcha required or invalid");
            } else {
                userOptional.get().setLoginAttempts(0);
                userRepository.save(userOptional.get());
            }
        }
        if(!passwordEncoder.matches(loginDto.getPassword(), userOptional.get().getPassword())) {
            userOptional.get().setLoginAttempts(userOptional.get().getLoginAttempts() + 1);
            userRepository.save(userOptional.get());
            throw new InvalidPasswordException(userOptional.get().getLoginAttempts() >= 3);
        }
        userOptional.get().setLoginAttempts(0);
        userOptional.get().setEntryDate(new Date());
        userRepository.save(userOptional.get());
        return jwtService.generateToken(userOptional.get());
    }

    public boolean captchaRequired(LoginDto loginDto) {
        Optional<User> userOptional = userRepository.findByUsername(loginDto.getUsername());
        if(userOptional.isEmpty()) {
            throw new InvalidUsernameException(loginDto.getUsername());
        }
        return userOptional.get().getLoginAttempts() >= 3;
    }

    public List<UserDto> getUsers() {
        List<User> users = userRepository.findAll();
        return userMapper.userListToUserDtoList(users);
    }

    public UserDto getUser(Long id) {
        Optional<User> user = userRepository.findById(id);
        if (user.isEmpty()) {
            throw new UserNotFoundException();
        }
        return userMapper.userToUserDto(user.get());
    }

    public void changeRoleOnUser(Long id, String[] newRoles) {
        Optional<User> user = userRepository.findById(id);
        if (user.isEmpty()) {
            throw new UserNotFoundException();
        }
        Set<Role> roles = Arrays.stream(newRoles)
                .map(roleName -> roleRepository.findByName(roleName))
                .collect(Collectors.toSet());
        System.out.println(roles.size());
        user.get().setRoles(roles);
        userRepository.save(user.get());
    }

    public Long getIdByUsername(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isEmpty()) {
            throw new UserNotFoundException();
        }
        return user.get().getId();
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
