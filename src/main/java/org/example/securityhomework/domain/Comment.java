package org.example.securityhomework.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "Comments")//추후 네임확인
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String content;

    private boolean del_yn;//이게 뭘까요?

    private LocalDateTime regdate = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="post_id")
    private Post post;

}

// id INT AUTO_INCREMENT PRIMARY KEY,
// content TEXT NOT NULL,
// del_yn BOOLEAN DEFAULT FALSE,
// regdate DATETIME DEFAULT CURRENT_TIMESTAMP,
// post_id INT NOT NULL,
// user_id INT NOT NULL,
// FOREIGN KEY (post_id) REFERENCES Posts(id),
// FOREIGN KEY (user_id) REFERENCES Users(id)