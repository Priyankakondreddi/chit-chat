package com.chat.repositry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chat.entity.User;

public interface UserRepository extends JpaRepository<User, String> {

	List<User> findByEmail(String email);

	List<User> findByEmailAndPassword(String email, String password);

}
