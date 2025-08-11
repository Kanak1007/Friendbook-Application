package com.Friendbook.in.Friendbook.service.Specificservice;

import com.Friendbook.in.Friendbook.dto.UserLoginReq;
import com.Friendbook.in.Friendbook.dto.UserRegisterReq;
import com.Friendbook.in.Friendbook.dto.UserResponseDto;
import com.Friendbook.in.Friendbook.model.User;

public interface Userservice {

  UserResponseDto saveuser(UserRegisterReq userRegisterReq);
  boolean loginUser(UserLoginReq request);
//  UserResponseDto getUserProfile(String email);
  String generateUniqueUsername(User user);

}
