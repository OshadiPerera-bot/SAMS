package lk.sams.DAO.Impl.Custom;

import lk.sams.DAO.Impl.LectureSheduleDAO;
import lk.sams.Entity.LectureSchedule;
import lk.sams.Entity.Payment;
import lk.sams.config.FactoryConfiguration;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LectureSheduleDAOImpl implements LectureSheduleDAO {
    @Override
    public boolean save(LectureSchedule entity) throws Exception {
        Session session = FactoryConfiguration.getInstance().getSession();
        Transaction tx = session.beginTransaction();
        session.save(entity);
        tx.commit();
        session.close();
        return true;
    }

    @Override
    public boolean update(LectureSchedule entity) throws Exception {
        return false;
    }

    @Override
    public boolean delete(String ID) throws Exception {
        return false;
    }

    @Override
    public List<LectureSchedule> getAll() throws SQLException, ClassNotFoundException {
        List<LectureSchedule> all = new ArrayList<>();
        Session session = FactoryConfiguration.getInstance().getSession();
        Transaction transaction = session.beginTransaction();
        all = session.createQuery("from LectureSchedule").list();
        transaction.commit();
        session.close();
        return all;
    }

    @Override
    public LectureSchedule searchByID(String id) throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public String generateNextId() throws SQLException, ClassNotFoundException {
        return "";
    }

    @Override
    public List<String> getIds() {
        return List.of();
    }
}
