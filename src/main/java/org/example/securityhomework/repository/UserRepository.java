package org.example.securityhomework.repository;

import org.example.securityhomework.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    //Optional<user>........
}
