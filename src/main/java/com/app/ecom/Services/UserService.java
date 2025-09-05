package com.app.ecom.Services;

import com.app.ecom.Dtos.UserResponse;
import com.app.ecom.Dtos.UserRequest;
import com.app.ecom.Repository.UserRepository;
import com.app.ecom.Model.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService implements IUserService
{
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<UserResponse> fetchAllUsers()
    {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<UserResponse> addUser(UserRequest userRequest)  // Cambiado a UserRequest
    {
        User user = mapToUser(userRequest);  // Convertir UserRequest a User
        userRepository.save(user);
        return fetchAllUsers();
    }

    @Override
    public User getUserById(Long id)
    {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public boolean updateUser(Long id, UserRequest userRequest)  // Cambiado a UserRequest
    {
        return userRepository.findById(id).map(user -> {
            user.setFirstName(userRequest.getFirstName());
            user.setLastName(userRequest.getLastName());
            user.setEmail(userRequest.getEmail());
            user.setPhone(userRequest.getPhone());
            // user.setAddress(userRequest.getAddress());  // Si tienes este campo
            userRepository.save(user);
            return true;
        }).orElse(false);
    }

    // Convierte User a UserResponse
    private UserResponse mapToUserResponse(User user)
    {
        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPhone(user.getPhone());
        userResponse.setRole(user.getRole());
        // userResponse.setAddress(user.getAddress());  // Si tienes este campo
        return userResponse;
    }

    // Convierte UserRequest a User
    private User mapToUser(UserRequest userRequest)
    {
        User user = new User();
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());
        // user.setAddress(userRequest.getAddress());  // Si tienes este campo
        return user;
    }
}