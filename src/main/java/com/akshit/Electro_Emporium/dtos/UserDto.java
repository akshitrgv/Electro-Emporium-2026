package com.akshit.Electro_Emporium.dtos;

import jakarta.persistence.Column;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private int userId;
    private String userName;
    private String email;
    private String password;
    private String Gender;
    private String about;
}
