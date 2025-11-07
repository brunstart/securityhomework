package org.example.securityhomework.controller;

import lombok.RequiredArgsConstructor;
import org.example.securityhomework.domain.Comment;
import org.example.securityhomework.dto.CommentDto;
import org.example.securityhomework.service.CommentService;
import org.example.securityhomework.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;
    private final PostService postService;

    @PostMapping("/{id}/comments")
    public ResponseEntity<Comment> createComment(@RequestBody CommentDto commentDto) {
        Comment addComment = commentService.createComment(commentDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(addComment);
    }

    @GetMapping("/{id}/comments")
    public ResponseEntity<List<CommentDto>> getCommentByPostId(@PathVariable("id") Long id) {
        return ResponseEntity.ok(commentService.getCommentsByPostId(id));
    }

    @PutMapping("/{id}/comments/{commentId}")
    public ResponseEntity<Void> deleteCommment(@PathVariable("id") Long id,
                                               @PathVariable("commentId") Long commentId) {
        commentService.deleteComment(commentId);
        return ResponseEntity.noContent().build();
    }
}
