package org.example.securityhomework.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="Posts")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private Long user_id;
//FK user ID

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="user_id")
    private User user;

    //@OneToMany(mappedBy ="post")
    //private List<Comment> comments = new ArrayList<>();
}

// id INT AUTO_INCREMENT PRIMARY KEY,
// title VARCHAR(255) NOT NULL,
// content TEXT NOT NULL,
// posted_date DATETIME DEFAULT CURRENT_TIMESTAMP,
// user_id INT NOT NULL,
// FOREIGN KEY (user_id) REFERENCES Users(id)
