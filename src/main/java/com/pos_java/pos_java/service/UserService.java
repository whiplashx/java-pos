package com.pos_java.pos_java.service;

import com.pos_java.pos_java.model.User;
import com.pos_java.pos_java.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.mongodb.core.MongoTemplate;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<User> allUsers() {
        List<User> users = userRepository.findAll();
        System.out.println("Users found: " + users.size());
        System.out.println("Database: " + mongoTemplate.getDb().getName());
        System.out.println("Collection exists: " + mongoTemplate.collectionExists("user"));

        return users;
    }
}
