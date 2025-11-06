package org.example.securityhomework.service;

import jakarta.persistence.EntityNotFoundException;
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
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional// 뺄지 넣을지 후에 고민
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository = null;
    private Long id;

    //포스트 작성
    @Transactional
    public PostDto createPost(PostDto postDto) {
        Post post = new Post();
        post.setTitle(postDto.getTitle());
        post.setContent(postDto.getContent());
        post.setUser(postDto.getUser());
        postRepository.save(post);
        return postDto;
    }

    @Transactional
    public PostDto updatePost(Long id, PostDto postDto) {
        Post post = postRepository.findById(id).orElse(null);
        post.setTitle(postDto.getTitle());
        post.setContent(postDto.getContent());
        post.setUser(postDto.getUser());
        postRepository.save(post);
        return postDto;
    }
    @Transactional
    public void deletePost(Long id) {
        Post post = postRepository.findById(id).orElse(null);
        postRepository.delete(post);
    }

    @Transactional
    public List<PostDto> getPosts() {
        List<Post> postList = postRepository.findAll();
        List<PostDto> postDtoList = new ArrayList<>();
        for (Post post : postList) {
            PostDto postDto = new PostDto();
            postDto.setTitle(post.getTitle());
            postDto.setContent(post.getContent());
            postDto.setUser(post.getUser());
            postDtoList.add(postDto);
        }
        return postDtoList;
    }
    //특정 포스트조회
    @Transactional(readOnly = true)
    public PostDto getPost(Long id) {
        Post post = postRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(id + "를 찾을수 없다고"));
        PostDto postDto = new PostDto();
        postDto.setTitle(post.getTitle());
        postDto.setContent(post.getContent());
        postDto.setUser(post.getUser());

        return postDto;

    }




}

// createPost(): 게시글 작성
// updatePost(): 게시글 수정
// deletePost(): 게시글 삭제
// getPosts(): 페이징된 게시글 목록 조회
// getPost(): 특정 게시글 조회

// // 고객 정보, 고객의 주문 수 조회
// public List<Object[]> findCustomerOrderCount() {
//     Pageable pageable = PageRequest.of(0, 5);
//     List<Object[]> customers = customerRepository.findCustomerOrderCount(pageable);
//
//     // customers.forEach(customer -> {
//     //     String customerInfo = customer[0].toString();
//     //     Long orderCount = (Long) customer[1];
//     //     System.out.println("고객정보 : " + customerInfo + ", 주문 수 : " + orderCount);
//     // });
//
//     return customers;
// }

// 회원가입
// public User registerUser(UserRegisterDTO registerDTO) {
//     // DTO에 가져온 값을 엔티티에 옮겨 담을 필요가 있음
//     User user = new User();
//     user.setUsername(registerDTO.getUsername());
//     user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
//     user.setName(registerDTO.getName());
//     user.setEmail(registerDTO.getEmail());
//
//     Set<Role> roles = new HashSet<>();
//
//     // 컨트롤러에서 사용자가 권한을 하나도 선택하지 않았다면, 디폴트로 USER 권한을 부여하고,
//     if (registerDTO.getRoles() == null || registerDTO.getRoles().isEmpty()) {
//         Role userRole = roleRepository.findByName("USER")
//                 .orElseThrow(() -> new RuntimeException("USER 권한을 찾을 수 없습니다."));
//         roles.add(userRole);
//     }else{
//         // 권한을 선택했다면, 선택한 권한들..로 회원가입을 할것
//         for(String roleName : registerDTO.getRoles()){
//             Role role = roleRepository.findByName(roleName)
//                     .orElseThrow(() -> new RuntimeException(roleName + "권한을 찾을 수 없습니다."));
//             roles.add(role);
//         }
//     }
//
//     user.setRoles(roles);
//
//     return userRepository.save(user);
// }