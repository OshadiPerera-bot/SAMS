package lk.sams.DAO.Impl;

import lk.sams.DAO.CrudDAO;
import lk.sams.Entity.Course;

import java.sql.SQLException;

public interface CourseDAO extends CrudDAO<Course> {
    Course searchByName(String id) throws SQLException, ClassNotFoundException;
}
