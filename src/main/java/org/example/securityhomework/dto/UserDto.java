package org.example.securityhomework.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UserDto {
    private Long id;
    private String name;
    private String login_id;
    private String password;
    private String email;
    private LocalDateTime joinedDate;
}
