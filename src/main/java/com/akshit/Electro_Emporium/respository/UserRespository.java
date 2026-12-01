package com.akshit.Electro_Emporium.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.akshit.Electro_Emporium.Entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRespository extends JpaRepository<User,Integer> {
Optional<User> findByEmail(String email);
List<User> findByKeyword(String keyword);
}
