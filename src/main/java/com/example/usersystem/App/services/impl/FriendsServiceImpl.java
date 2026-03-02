package com.example.usersystem.App.services.impl;

import com.example.usersystem.App.repositories.FriendsRepository;
import com.example.usersystem.App.services.FriendsService;
import com.example.usersystem.App.util.UserUtil;
import org.springframework.stereotype.Service;

@Service
public class FriendsServiceImpl implements FriendsService {

    private final FriendsRepository friendsRepository;
    private final UserUtil userUtil;

    public FriendsServiceImpl(FriendsRepository friendsRepository, UserUtil userUtil) {
        this.friendsRepository = friendsRepository;
        this.userUtil = userUtil;
    }

}
