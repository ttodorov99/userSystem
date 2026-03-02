package com.example.usersystem.App.services;

import com.example.usersystem.App.entities.Users;

public interface UsersService {

    void addUsers();

    Users getUserIdByNames();

    void setFriends();
}
