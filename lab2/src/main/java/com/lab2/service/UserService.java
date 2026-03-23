package com.lab2.service;

import com.lab2.model.User;
import com.lab2.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        log.info("Отримання всіх користувачів з БД");
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        log.info("Пошук користувача за ID: {}", id);
        return userRepository.findById(id);
    }

    public Optional<User> getUserByEmail(String email) {
        log.info("Пошук користувача за email: {}", email);
        return userRepository.findByEmail(email);
    }

    public User createUser(User user) {
        log.info("Створення нового користувача: {}", user.getName());

        if (userRepository.existsByEmail(user.getEmail())) {
            log.error("Користувач з email {} вже існує", user.getEmail());
            throw new RuntimeException("Користувач з таким email вже існує");
        }

        if (user.getCreatedAt() == null) {
            user.setCreatedAt(java.time.LocalDateTime.now());
        }

        User savedUser = userRepository.save(user);
        log.info("Користувача створено з ID: {}", savedUser.getId());
        return savedUser;
    }

    public void deleteUser(Long id) {
        log.info("Видалення користувача з ID: {}", id);
        userRepository.deleteById(id);
    }
}
