package learn.springboot.service;

import learn.springboot.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
  private Map<Integer, User>userDB;

  public UserService() {
    this.userDB = new HashMap<>();
  }

  public User createUser(User user) {
    userDB.put(user.getId(), user);
    return user;
  }

  public List<User> getAllUsers() {
    return new ArrayList<>(userDB.values());
  }

  public User getUserById(Integer id) {
    return userDB.getOrDefault(id, null);
  }
}
