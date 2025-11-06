package org.example.securityhomework.dto;

import lombok.Getter;
import lombok.Setter;
import org.example.securityhomework.domain.User;

@Getter
@Setter
public class PostDto {
    private Long id;
    private String title;
    private String content;
    private Long user_id;

    private User user;
}
