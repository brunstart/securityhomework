package org.example.securityhomework.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "Users")//추후 확인
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(unique = true, nullable = false, length = 100)
    private String login_id;

    @Column(nullable = false, length = 100)
    private String password;

    @Column(nullable = false, length = 100)
    private String email;

    private LocalDateTime joinedDate = LocalDateTime.now();
}

// CREATE TABLE Users (
//  id INT AUTO_INCREMENT PRIMARY KEY,
//  name VARCHAR(100) NOT NULL,
//  login_id VARCHAR(100) UNIQUE NOT NULL,
//  password VARCHAR(100) NOT NULL,
//  email VARCHAR(100) NOT NULL,
//  joined_date DATETIME DEFAULT CURRENT_TIMESTAMP
// );
