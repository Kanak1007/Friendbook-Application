package com.Friendbook.in.Friendbook.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserLoginReq {

    @NotNull(message = "username should not be null")
    @NotBlank(message = "username should not be blank")
    private String email;

    @NotNull(message = "password should not be null")
    @NotBlank(message = "password should not be blank")
    private String password;
}
