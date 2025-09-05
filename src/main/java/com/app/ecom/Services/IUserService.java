package com.app.ecom.Services;

import com.app.ecom.Dtos.UserRequest;
import com.app.ecom.Dtos.UserResponse;
import com.app.ecom.Model.User;

import java.util.List;

public interface IUserService
{
    public List<UserResponse>fetchAllUsers();
    public List<UserResponse> addUser(UserRequest user);
    public User getUserById(Long id);
    boolean updateUser(Long id,UserRequest UpdateUser);
}
