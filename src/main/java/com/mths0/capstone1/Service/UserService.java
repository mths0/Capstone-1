package com.mths0.capstone1.Service;

import com.mths0.capstone1.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

@Service
public class UserService {

    private ArrayList<User> users = new ArrayList<>();

    public ArrayList<User> getUsers() {
        return users;
    }

    public void createUser(User user) {
        user.setIsPremium(false);
        user.setHistory(new ArrayList<>());
        user.setRole(user.getRole().toLowerCase()); // to enforce lower case roles
        users.add(user);
    }

    public boolean updateUser(String userId, User updatedUser) {

        for (User user : users) {
            if (user.getId().equals(userId)) {
                // to not loss any data
                updatedUser.setIsPremium(user.getIsPremium());
                updatedUser.setHistory(user.getHistory());
                users.set(users.indexOf(user), updatedUser);
                return true;
            }
        }
        return false;
    }


    public boolean deleteUser(String userId) {

        for (User user : users) {
            if (user.getId().equals(userId)) {
                users.remove(user);
                return true;
            }
        }
        return false;
    }

    public User getUserById(String userId) {
        for (User user : users) {
            if (user.getId().equals(userId)) {
                return user;
            }
        }
        return null;

    }

    /*
     *  1 => amount paid successfully
     * -1 => user was not found
     * -2 => balance is not enough
     * */
    public int payAmount(String userId, double amount) {
        User user = this.getUserById(userId);

        if (user == null) {
            return -1;
        }
        if (user.getBalance() >= amount) {
            //! round balance
            user.setBalance(Math.round((user.getBalance() - amount) * 100.0) / 100.0);
            return 1;
        }
        return -2;
    }

    public ArrayList<String> getPurchaseHistory(String userId) {
        User user = this.getUserById(userId);

        if (user == null) {
            return null;
        }
        return user.getHistory();
    }

    public void addToHistory(String userId, String item) {
        User user = this.getUserById(userId);
        if (user == null) {
            return;
        }
        user.getHistory().add(item);
    }


    /*
     *  1 => user was upgraded to premium successfully
     * -1 => user was not found
     * -2 => balance is not enough
     * -3 => user is already premium
     * */
    public int subscribe(String userId) {
        User user = this.getUserById(userId);
        if (user == null) {
            return -1;
        }
        if (user.getIsPremium()) {
            return -3;
        }

        int paymentStatus = this.payAmount(userId, 130);

        if (paymentStatus == 1) {
            user.setIsPremium(true);
            user.getHistory().add("Type=Subscription, Product name=Premium subscription, Amount=130");
            return 1;
        }
        return paymentStatus;
    }

    /*
     *  1 => amount was updated successfully
     * -1 => user was not found
     * -2 => amount should be positive
     * */
    public int deposit(String userId, double amount) {
        User user = this.getUserById(userId);

        if (user == null) {
            return -1;
        }
        if (amount <= 0) {
            return -2;
        }
        user.getHistory().add("Type=Deposit, Amount=" + amount);
        user.setBalance(user.getBalance() + amount);
        return 1;
    }


}
