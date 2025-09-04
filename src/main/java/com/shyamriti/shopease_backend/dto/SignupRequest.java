package com.shyamriti.shopease_backend.dto;

import lombok.Data;

@Data
public class SignupRequest {
   private String name;
   private String email;
   private String password;
}
