package web.dao;

import web.model.User;

import java.util.List;

public interface UserDao {

    List<User> getUsers();
    void saveUser (User user);
    User getUser (int id);
    void updateUser (User user);
    void deleteUser (int id);
}
