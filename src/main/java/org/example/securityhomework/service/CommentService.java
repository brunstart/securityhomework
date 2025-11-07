package org.example.securityhomework.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.securityhomework.domain.Comment;
import org.example.securityhomework.domain.Post;
import org.example.securityhomework.dto.CommentDto;
import org.example.securityhomework.dto.PostDto;
import org.example.securityhomework.repository.CommentRepository;
import org.example.securityhomework.repository.PostRepository;
import org.example.securityhomework.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    @Transactional
    public Comment createComment(CommentDto commentDto) {
        Comment addComment = new Comment();
        addComment.setContent(commentDto.getContent());
        addComment.setDel_yn(commentDto.isDel_yn());
        // addComment.setUser(userService.findUserById(commentDto.getUser_id()));
        addComment.setUser(userRepository.findById(commentDto.getUser_id()).orElse(null));
        // PostDto postDto = postService.getPost(commentDto.getPost_id());
        // Post post = new Post();
        // post.setId(postDto.getId());
        // post.setContent(postDto.getContent());
        // post.setTitle(postDto.getTitle());
        // post.setUser(userService.findUserById(commentDto.getUser_id()));
        // addComment.setPost(post);

        Post post = postRepository.findById(commentDto.getPost_id()).orElseThrow(() -> new EntityNotFoundException(commentDto.getPost_id() + "를 찾을 수 없습니다"));
        addComment.setPost(post);

        commentRepository.save(addComment);
        return addComment;
    }

    @Transactional(readOnly = true)
    public List<CommentDto> getCommentsByPostId(Long postId) {
        List<Comment> commentList = commentRepository.findAllByPostId(postId);
        List<CommentDto> commentDtoList = new ArrayList<>();

        for (Comment comment : commentList) {
            CommentDto commentDto = new CommentDto();
            commentDto.setId(comment.getId());
            commentDto.setContent(comment.getContent());
            commentDto.setDel_yn(comment.isDel_yn());
            commentDto.setUser_id(comment.getUser().getId());
            commentDto.setPost_id(comment.getPost().getId());
            commentDto.setRegdate(comment.getRegdate());

            if (commentDto.isDel_yn()) {
                continue;
            }
            commentDtoList.add(commentDto);
        }

        return commentDtoList;
    }

    @Transactional
    public void deleteComment(Long id) {
        Comment comment = commentRepository.findById(id).orElseThrow(() -> new RuntimeException(id + "번 코멘트를 찾을 수 없음"));
        comment.setDel_yn(true);    // 소프트 삭제
        commentRepository.save(comment);
    }
}
