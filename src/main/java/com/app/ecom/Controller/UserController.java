package com.app.ecom.Controller;

import com.app.ecom.Services.IUserService;
import com.app.ecom.Model.User;
import com.app.ecom.Dtos.UserResponse;
import com.app.ecom.Dtos.UserRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController
{
    private final IUserService userService;

    @Autowired
    public UserController(IUserService userService)
    {
        this.userService = userService;
    }

    @GetMapping("/api/users")
    public List<UserResponse> getAllUsers()
    {
        return userService.fetchAllUsers();
    }

    @GetMapping("/api/user/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id)
    {
//        var user= userService.getUserById(id);
//        if (user == null)
//        {
//            return ResponseEntity.notFound().build();
//        }
//        return ResponseEntity.ok(user);

        User user = userService.getUserById(id);
        return user == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(user);
    }

    @PostMapping("/api/users")
    public List<UserResponse> createUsers(@RequestBody UserRequest userRequest)  // Cambiado a UserRequest
    {
        if (userRequest == null)
        {
            return new ArrayList<>();
        }
        else
        {
            return userService.addUser(userRequest);  // El servicio ahora recibe UserRequest
        }
    }

    @PutMapping("/api/users/{id}")
    public ResponseEntity<String> updateUser(@RequestBody UserRequest userRequest, @PathVariable Long id)  // Cambiado a UserRequest
    {
        var response = userService.updateUser(id, userRequest);  // El servicio ahora recibe UserRequest
        return response ? ResponseEntity.ok("User Updated Successfully") : ResponseEntity.badRequest().body("User Not Updated");
    }
}