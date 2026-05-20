package com.example.gradlePractice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.gradlePractice.entity.User;
import com.example.gradlePractice.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;
	
	//전체 조회
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}
	
	//저장
	public User saveUser(User user) {
		return userRepository.save(user);
	}
	
	//삭제
	public void deleteUser(Long id) {
		userRepository.deleteById(id);
	}
	
}
