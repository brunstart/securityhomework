package org.example.securityhomework.dto;

import lombok.Getter;
import lombok.Setter;
import org.example.securityhomework.domain.Post;
import org.example.securityhomework.domain.User;

import java.time.LocalDateTime;

@Getter
@Setter
public class CommentDto {
    private Long id;
    private String content;
    private boolean del_yn;
    private Long user_id;
    private Long post_id;
    private LocalDateTime regdate;
}
