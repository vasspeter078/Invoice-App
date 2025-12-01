package com.vasspeter078.invoice_app_server.controller;

import com.vasspeter078.invoice_app_server.dto.LoginDto;
import com.vasspeter078.invoice_app_server.dto.RegisterDto;
import com.vasspeter078.invoice_app_server.dto.UserDto;
import com.vasspeter078.invoice_app_server.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody RegisterDto registerDto) {
        System.out.println(registerDto.getRole());
        this.userService.register(registerDto);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("message", "Registration was successful"));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginDto loginDto) {
        String token = this.userService.login(loginDto);
        boolean captchaRequired = this.userService.captchaRequired(loginDto);
        Long id = this.userService.getIdByUsername(loginDto.getUsername());
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("jwt", token, "captchaRequired", captchaRequired, "id", id));
    }

    @GetMapping("/")
    public ResponseEntity<List<UserDto>> getUsers() {
        List<UserDto> users = this.userService.getUsers();
        return ResponseEntity.status(HttpStatus.OK).body(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
        UserDto user = this.userService.getUser(id);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> changeRoleOnUser(@PathVariable Long id, @RequestBody String[] roles) {
        this.userService.changeRoleOnUser(id, roles);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("message", "Role changed"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteUser(@PathVariable Long id) {
        this.userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("message", "User deleted"));
    }
}
