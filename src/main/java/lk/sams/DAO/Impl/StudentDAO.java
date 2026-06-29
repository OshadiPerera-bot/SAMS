package lk.sams.DAO.Impl;

import lk.sams.DAO.CrudDAO;
import lk.sams.Entity.Student;

import java.sql.SQLException;

public interface StudentDAO extends CrudDAO<Student> {
    public Student searchByContact(String id) throws SQLException, ClassNotFoundException;
    }
