package com.akshit.Electro_Emporium.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import org.hibernate.annotations.Collate;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="users")
public class User {
    @Id
    @Column(name="userid")
    private int userId;
    @Column(name="username")
    private String userName;
    @Column(name="email",unique=true)
    private String email;
    @Column(name="password")
    private String password;
    @Column(name="gender")
    private String Gender;
    @Column(name="about",length = 1000)
    private String about;
}
