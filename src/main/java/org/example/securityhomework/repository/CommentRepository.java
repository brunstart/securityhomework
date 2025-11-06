package org.example.securityhomework.repository;

import org.example.securityhomework.domain.Comment;
import org.example.securityhomework.domain.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    
    //Comment findByUsername(Long user_id, Long comment_id); //사용 불명

}
