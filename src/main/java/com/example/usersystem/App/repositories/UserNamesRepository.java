package com.example.usersystem.App.repositories;

import com.example.usersystem.App.entities.UserNames;
import com.example.usersystem.App.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserNamesRepository extends JpaRepository<UserNames, Integer> {

    UserNames findByFirstNameAndLastName(String firstName, String lastName);
}
