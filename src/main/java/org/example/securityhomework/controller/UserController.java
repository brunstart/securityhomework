package org.example.securityhomework.controller;

import lombok.RequiredArgsConstructor;
import org.example.securityhomework.domain.Post;
import org.example.securityhomework.domain.User;
import org.example.securityhomework.dto.PostDto;
import org.example.securityhomework.dto.UserDto;
import org.example.securityhomework.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody UserDto userDto) {
        User addUser = userService.createUser(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(addUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable("id") Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.findAllUsers());
    }
}
