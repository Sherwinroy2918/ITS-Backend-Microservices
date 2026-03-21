package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.Issue;
import com.deloitte.dto.LoginDto;
import com.deloitte.dto.SignUpDto;
import com.deloitte.entity.User;
import com.deloitte.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Operation(summary="Register a new User")
    @PostMapping("/signup")
    public ResponseEntity<User> createUser(@Valid @RequestBody SignUpDto signUpDto) {

        User user = userService.createUser(signUpDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @Operation(summary="Login Functionality")
    @PostMapping("/login")
    public ResponseEntity<User> login(@Valid @RequestBody LoginDto dto){

        User user = userService.login(dto.getEmail(), dto.getPassword());
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @Operation(summary="Get User by UserId")
    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable int userId) {

        User user = userService.getUserById(userId);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @Operation(summary="Get all users")
    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUsers() {

        return ResponseEntity.ok(userService.getAllUsers());
    }
    
    @Operation(summary="Delete a User")
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable int userId) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary="Get all Issues By UserId")
    @GetMapping("/{userId}/issues")
    public ResponseEntity<List<Issue>> getIssuesByUser(@PathVariable int userId){

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userService.getIssuesByUserId(userId));
    }

    @Operation(summary="Get all Issues By UserName")
    @GetMapping("/username/{username}/issues")
    public ResponseEntity<List<Issue>> getIssuesByUsername(@PathVariable String username){

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userService.getIssuesByUsername(username));
    }

   
}
