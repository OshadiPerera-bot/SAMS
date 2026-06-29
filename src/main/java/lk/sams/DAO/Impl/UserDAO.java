package lk.sams.DAO.Impl;

import lk.sams.DAO.CrudDAO;
import lk.sams.Entity.User;

import java.util.List;

public interface UserDAO extends CrudDAO<User> {
    public User searchByUsername(String username);

    List<String> getUserIds();
}
