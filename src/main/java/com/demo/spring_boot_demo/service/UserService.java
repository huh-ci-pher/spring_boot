package com.demo.spring_boot_demo.service;

import com.demo.spring_boot_demo.exceptions.UserNotFoundException;
import com.demo.spring_boot_demo.repository.UserRepository;
import com.demo.spring_boot_demo.user.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {


    @Autowired
    private UserRepository userRepository;

    private final Logger logger;

    public UserService() {
        logger = LoggerFactory.getLogger(UserService.class);
    }

    public User createUser(User user) {
        logger.info("Creating User.....INFO");
        logger.debug("Creating User.....DEBUG");
        logger.trace("Creating User.....TRACE");
        logger.warn("Creating User.....WARN");
        logger.error("Creating User.....ERROR");
        logger.info(user.getEmail());
        return userRepository.save(user);

    }

    public User updateUser(User user) {
//        Long id = user.getId();
//        if (id == null || !userRepository.existsById(id)) {
//            throw new UserNotFoundException("User with ID " + id + " does not exist");
//        }
//        User updateUser = userRepository.getReferenceById(id);
//        updateUser.setName(user.getName());
//        updateUser.setEmail(user.getEmail());
//        return userRepository.save(updateUser);

        Optional<User> userOptional = userRepository.findById(user.getId());
        User existing = userOptional.orElseThrow(() -> new UserNotFoundException("User with ID " + user.getId() + " " +
                "does " +
                "not exist"));
        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        return userRepository.save(existing);

    }

    public boolean deleteUser(Long id) {
        if (!userRepository.existsById(id))
            throw new UserNotFoundException("User with ID " + id + " does not exist");
        userRepository.deleteById(id);
        return true;
    }

    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();
        if (users.isEmpty()) {
            throw new NullPointerException("No users found in  the database");
        }
        return users;
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User with ID " + id + " does not exist"));
    }

    public List<User> searchUsers(String name, String email) {
//        return userRepository.findAll()
//                .stream()
//                .filter(x -> x.getName().equalsIgnoreCase(name))
//                .filter(x -> x.getEmail().equalsIgnoreCase(email))
//                .toList();
        return userRepository.findByNameIgnoreCaseAndEmailIgnoreCase(name, email);
    }

}
