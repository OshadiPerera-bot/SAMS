package lk.sams.DAO.Impl;

import lk.sams.DAO.CrudDAO;
import lk.sams.Entity.Login;

public interface LoginDAO extends CrudDAO<Login> {

    Login getLastLogin();
}
