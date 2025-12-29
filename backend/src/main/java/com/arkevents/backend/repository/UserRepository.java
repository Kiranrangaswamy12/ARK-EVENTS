package com.arkevents.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arkevents.backend.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    // ✅ REQUIRED FOR REGISTRATION DUPLICATE CHECK
    User findByEmail(String email);

    // ✅ REQUIRED FOR LOGIN
    User findByEmailAndPassword(String email, String password);
}
