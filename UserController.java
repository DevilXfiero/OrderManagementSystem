package com.OrderManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class UserController {

    List<User> userIds;
    

    public UserController() {
        this.userIds = new ArrayList<>();
    }

    public void addUser(User u) {
        this.userIds.add(u);
    }

    public void removeUser(User u) {
        this.userIds.remove(u);
    }

    

}
