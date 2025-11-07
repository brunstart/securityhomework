package org.example.securityhomework.controller;

import lombok.RequiredArgsConstructor;
import org.example.securityhomework.domain.Post;
import org.example.securityhomework.dto.PostDto;
import org.example.securityhomework.service.CommentService;
import org.example.securityhomework.service.PostService;
import org.example.securityhomework.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;
    private final CommentService commentService;

    @GetMapping
    public ResponseEntity<List<PostDto>> getAllPosts() {
        List<PostDto> posts = postService.getPosts();
        // List<Post> PostList = new ArrayList<>();
        // for (PostDto postDto : posts) {
        //     Post post = new Post();
        //     post.setId(postDto.getId());
        //     post.setTitle(postDto.getTitle());
        //     post.setContent(postDto.getContent());
        //     post.setUser(userService.findUserById(postDto.getUser_id()));
        //     PostList.add(post);
        // }
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostDto> getPost(@PathVariable("id") Long id) {
        return ResponseEntity.ok(postService.getPost(id));
    }

    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody PostDto postDto) {
        Post addPost = postService.createPost(postDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(addPost);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostDto> updatePost(@PathVariable("id") Long id, @RequestBody PostDto postDto) {
        return ResponseEntity.ok(postService.updatePost(id, postDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable("id") Long id) {
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}
