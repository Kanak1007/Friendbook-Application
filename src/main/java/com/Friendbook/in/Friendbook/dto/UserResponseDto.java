package com.Friendbook.in.Friendbook.dto;


import lombok.*;



@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {


    private String fullName;

    private String username;

    private String email;


}
