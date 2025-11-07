package org.example.securityhomework.service;

import lombok.RequiredArgsConstructor;
import org.example.securityhomework.domain.User;
import org.example.securityhomework.dto.UserDto;
import org.example.securityhomework.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    public final UserRepository userRepository;

    @Transactional
    public User createUser(UserDto userDto) {
        User addUser = new User();
        addUser.setEmail(userDto.getEmail());
        addUser.setPassword(userDto.getPassword());
        addUser.setName(userDto.getName());
        addUser.setLogin_id(userDto.getLogin_id());

        userRepository.save(addUser);

        return addUser;
    }

    @Transactional
    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User findUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
}

// createUser(): 회원 가입 기능 구현
// loginId 중복 체크
// 중복 시 DuplicateUserException 예외 발생
// deleteUser(): 회원 삭제 기능 구현
// 존재하지 않는 회원인 경우 UserNotFoundException 예외 발생