package com.example.usersystem.App.controllers;

import com.example.usersystem.App.services.FriendsService;
import com.example.usersystem.App.services.TownsService;
import com.example.usersystem.App.services.UserNamesService;
import com.example.usersystem.App.services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Controller;

@Controller
public class AppController implements CommandLineRunner {

    private final UsersService usersService;
    private final TownsService townsService;
    private final FriendsService friendsService;
    private final UserNamesService userNamesService;


    @Autowired
    public AppController(UsersService usersService, TownsService townsService, FriendsService friendsService, UserNamesService userNamesService) {
        this.usersService = usersService;
        this.townsService = townsService;
        this.friendsService = friendsService;
        this.userNamesService = userNamesService;
    }


    @Override
    public void run(String... args) throws Exception {

       // this.usersService.addUsers();
        //this.townsService.addTown();

        System.out.println(String.format("%s, %s",
                this.usersService.getUserIdByNames().getUsername(), this.usersService.getUserIdByNames().getId()));
    }

}
