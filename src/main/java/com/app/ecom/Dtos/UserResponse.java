package com.app.ecom.Dtos;

import com.app.ecom.Model.UserRole;
import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private  String firstName;
    private  String lastName;
    private  String email;
    private String phone;
    private UserRole role ;
    private AddressDto address;
}
