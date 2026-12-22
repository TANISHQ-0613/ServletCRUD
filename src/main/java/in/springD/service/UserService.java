
package in.springD.service;

import in.springD.model.User;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class UserService {

    private Map<Integer, User> userDb;

    public UserService() {
        userDb = new HashMap<>();
    }

    // Create user
    public User createUser(User userReq) {

        userDb.put(userReq.getId(), userReq);

        return userReq;
    }

    // Get user by ID
    public User getUserById(Integer id) {

        return userDb.get(id);
    }

    // Get all users
    public List<User> getAllUsers() {

        return new ArrayList<>(userDb.values());
    }

    // Update user
    public User updateUser(User userReq) {

        if (!userDb.containsKey(userReq.getId())) {
            return null;
        }

        userDb.put(userReq.getId(), userReq);

        return userReq;
    }

    // Delete user
    public boolean deleteUser(Integer id) {

        if (!userDb.containsKey(id)) {
            return false;
        }

        userDb.remove(id);

        return true;
    }
}
