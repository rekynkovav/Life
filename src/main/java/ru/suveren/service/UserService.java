package ru.suveren.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.suveren.entity.User;
import ru.suveren.repositories.UserRepository;

@Service
public class UserService {

    @Autowired
    public void setUserRepository(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    private UserRepository userRepository;

    public User saveUser(User user){
        return userRepository.save(user);
    }
}
