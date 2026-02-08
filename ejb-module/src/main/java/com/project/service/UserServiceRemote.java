package com.project.service;

import com.project.model.User;

import javax.ejb.Remote;

@Remote
public interface UserServiceRemote {
    User getUserByName(String username);
    void updateUser(User user);
}
