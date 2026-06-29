package lk.sams.BO.Impl;

import lk.sams.BO.LoginBO;
import lk.sams.DAO.DAOFactory;
import lk.sams.DAO.Impl.LoginDAO;
import lk.sams.DTO.LoginDTO;
import lk.sams.Entity.Login;

import java.sql.SQLException;

public class LoginBOImpl implements LoginBO {
    LoginDAO loginDAO = (LoginDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DaoType.Login);

    @Override
    public boolean save(LoginDTO dto) throws Exception {
        return loginDAO.save(new Login(dto.getLogin(),dto.getUserID(),dto.getDate()));
    }

    @Override
    public String generateNextId() throws SQLException, ClassNotFoundException {
        return loginDAO.generateNextId();
    }
}
