package com.akshit.Electro_Emporium.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.akshit.Electro_Emporium.Entity.User;
public interface UserRespository extends JpaRepository<User,Integer> {

}
