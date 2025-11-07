package org.example.securityhomework.service;

import jakarta.persistence.EntityNotFoundException;
import org.example.securityhomework.domain.Comment;
import org.example.securityhomework.dto.CommentDto;
import org.example.securityhomework.repository.CommentRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.securityhomework.domain.Post;
import org.example.securityhomework.dto.PostDto;
import org.example.securityhomework.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final UserService userService;
    private final CommentRepository commentRepository;

    //포스트 작성
    @Transactional
    public Post createPost(PostDto postDto) {
        Post post = new Post();
        post.setTitle(postDto.getTitle());
        post.setContent(postDto.getContent());
        post.setUser(userService.findUserById(postDto.getUser_id()));
        postRepository.save(post);
        return post;
    }

    @Transactional
    public PostDto updatePost(Long id, PostDto postDto) {
        Post post = postRepository.findById(id).orElse(null);
        post.setId(id);
        post.setTitle(postDto.getTitle());
        post.setContent(postDto.getContent());
        postRepository.save(post);
        return postDto;
    }
    @Transactional
    public void deletePost(Long id) {
        // 해당 게시글의 댓글 삭제
        // List<Comment> commentList = commentRepository.findAllByPostId(id);
        // for (Comment comment : commentList) {
        //     comment.setDel_yn(true);
        //     commentRepository.save(comment);
        // }

        if(!postRepository.existsById(id)) {
            throw new EntityNotFoundException("Post with id " + id + " not found");
        }

        postRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<PostDto> getPosts() {
        List<Post> postList = postRepository.findAll();
        List<PostDto> postDtoList = new ArrayList<>();
        for (Post post : postList) {
            PostDto postDto = new PostDto();
            postDto.setId(post.getId());
            postDto.setTitle(post.getTitle());
            postDto.setContent(post.getContent());
            postDto.setUser_id(post.getUser().getId());
            postDtoList.add(postDto);
        }
        return postDtoList;
    }
    //특정 포스트조회
    @Transactional(readOnly = true)
    public PostDto getPost(Long id) {
        Post post = postRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(id + "를 찾을 수 없습니다"));
        PostDto postDto = new PostDto();
        postDto.setId(post.getId());
        postDto.setTitle(post.getTitle());
        postDto.setContent(post.getContent());
        postDto.setUser_id(post.getUser().getId());

        return postDto;
    }
}
