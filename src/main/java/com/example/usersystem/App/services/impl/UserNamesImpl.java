package com.example.usersystem.App.services.impl;

import com.example.usersystem.App.entities.Users;
import com.example.usersystem.App.repositories.UserNamesRepository;
import com.example.usersystem.App.services.UserNamesService;
import org.springframework.stereotype.Service;

@Service
public class UserNamesImpl implements UserNamesService {

    private final UserNamesRepository userNamesRepository;

    public UserNamesImpl(UserNamesRepository userNamesRepository) {
        this.userNamesRepository = userNamesRepository;
    }

    @Override
    public Integer getUserNamesId() {
        return this.userNamesRepository.findByFirstNameAndLastName("Mihaela", "Nikolova").getId();
    }
}
