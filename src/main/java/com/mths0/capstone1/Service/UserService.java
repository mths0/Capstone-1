package com.mths0.capstone1.Service;

import com.mths0.capstone1.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class UserService {

    private ArrayList<User> users = new ArrayList<>();

    public ArrayList<User> getUsers() {
        return users;
    }

    public void createUser(User user) {
        user.setRole(user.getRole().toLowerCase()); // to enforce lower case roles
        users.add(user);
    }

    public boolean updateUser(String id, User updatedUser) {

        for (User user : users) {
            if (user.getId().equals(id)) {
                users.set(users.indexOf(user), updatedUser);
                return true;
            }
        }
        return false;
    }


    public boolean deleteUser(String id) {

        for (User user : users) {
            if (user.getId().equals(id)) {
                users.remove(user);
                return true;
            }
        }
        return false;
    }

    public User getUserById(String id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null;

    }

    /*
     *  1 => amount paid successfully
     * -1 => user was not found
     * -2 => balance is no enough
     * */
    public int payAmount(String id, double amount) {
        User user = this.getUserById(id);

        if (user == null) {
            return -1;
        }
        if (user.getBalance() >= amount) {
            user.setBalance(user.getBalance() - amount);
            return 1;
        }
        return -2;
    }


}
