package com.examly.springapp.controller;

import java.util.ArrayList;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {


    private static List<Map<String, Object>> users = new ArrayList<>();


    @PostMapping
    public ResponseEntity<?> addUser(@RequestBody Map<String, Object> user) {
        user.put("id", users.size() + 1);
        users.add(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

 
    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(users);
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable int id) {
        for (Map<String, Object> user : users) {
            if ((int) user.get("id") == id) {
                return ResponseEntity.ok(user);
            }
        }
        return ResponseEntity.notFound().build();
    }

 
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable int id,
                                        @RequestBody Map<String, Object> updatedUser) {
        for (Map<String, Object> user : users) {
            if ((int) user.get("id") == id) {
                user.put("username", updatedUser.get("username"));
                user.put("email", updatedUser.get("email"));
                user.put("role", updatedUser.get("role"));
                return ResponseEntity.ok(user);
            }
        }
        return ResponseEntity.notFound().build();
    }


    @GetMapping("/role/{role}")
    public ResponseEntity<?> getUsersByRole(@PathVariable String role) {

        List<Map<String, Object>> result = new ArrayList<>();

        for (Map<String, Object> user : users) {
            if (user.get("role").toString().equalsIgnoreCase(role)) {
                result.add(user);
            }
        }

        if (result.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No users found with role: " + role);
        }

        return ResponseEntity.ok(result);
    }

 @GetMapping("/username/{username}/role/{role}")
    public ResponseEntity<?> getUserByUsernameAndRole(
            @PathVariable String username,
            @PathVariable String role) {

        List<Map<String, Object>> result = new ArrayList<>();

        for (Map<String, Object> user : users) {
            if (user.get("username").equals(username)
                    && user.get("role").equals(role)) {
                result.add(user);
            }
        }

        return ResponseEntity.ok(result);
    }

}
