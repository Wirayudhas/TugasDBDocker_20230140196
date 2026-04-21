package com.praktikumDB.praktikumDB.repositori;

import com.praktikumDB.praktikumDB.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository <User, String>{
}
