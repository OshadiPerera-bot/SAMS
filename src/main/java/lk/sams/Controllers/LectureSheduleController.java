package lk.sams.Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import lk.sams.DAO.DAOFactory;
import lk.sams.DAO.Impl.CourseDAO;
import lk.sams.DAO.Impl.LectureSheduleDAO;
import lk.sams.DAO.Impl.UserDAO;
import lk.sams.DTO.CourseDTO;
import lk.sams.Entity.Course;
import lk.sams.Entity.LectureSchedule;
import lk.sams.Entity.User;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class LectureSheduleController {

    public Button btnBack;
    @FXML
    private Button addButton;

    @FXML
    private TableColumn<?, ?> courseIdCol;

    @FXML
    private TextField courseIdField;

    @FXML
    private TableColumn<?, ?> dateCol;

    @FXML
    private DatePicker datePicker;

    @FXML
    private TableColumn<?, ?> lectureIdCol;

    @FXML
    private TextField lectureIdField;

    @FXML
    private TableView<LectureSchedule> lectureTable;

    @FXML
    private TableColumn<?, ?> scheduleIdCol;

    @FXML
    private TableColumn<?, ?> studentNameCol;

    UserDAO userDAO = (UserDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DaoType.User);
    LectureSheduleDAO lectureSheduleDAO = (LectureSheduleDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DaoType.lecture_schedule);
    CourseDAO courseDAO = (CourseDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DaoType.Course);

    public void initialize() throws SQLException, ClassNotFoundException {
        getAll();
        setCellValueFactory();
    }
    private void setCellValueFactory() {
        scheduleIdCol.setCellValueFactory(new PropertyValueFactory<>("lecture_schedule_id"));
        lectureIdCol.setCellValueFactory(new PropertyValueFactory<>("lecture_id"));
        courseIdCol.setCellValueFactory(new PropertyValueFactory<>("course_id"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));

    }

    private void getAll() throws SQLException, ClassNotFoundException {
        ObservableList<LectureSchedule> obList = FXCollections.observableArrayList();
try{

    List<LectureSchedule> lectureScheduleList = lectureSheduleDAO.getAll();
    for(LectureSchedule lectureSchedule_1 : lectureScheduleList){
        obList.add(lectureSchedule_1);
    }
    lectureTable.setItems(obList);
} catch (SQLException e) {
    throw new RuntimeException(e);
} catch (ClassNotFoundException e) {
    throw new RuntimeException(e);
}
    }

    @FXML
    void handleAddBtnOnAction(ActionEvent event) throws Exception {
       try{
           String lectureID = lectureIdField.getText();
           Date date = Date.valueOf(datePicker.getValue().toString());
           String courseID = courseIdField.getText();

           if(lectureID == null && courseID == null && date == null) {
               new Alert(Alert.AlertType.ERROR, "Lecture id or Course ID is null please Check").show();
           }

           User user  = userDAO.searchByID(lectureID);
           Course course = courseDAO.searchByID(courseID);

           if(user == null && course == null) {
               new Alert(Alert.AlertType.ERROR, "Invalid Credentials").show();
           }

           if(user.getPosition().equals("Admin")){
               new Alert(Alert.AlertType.ERROR, "User Is Not Lecture").show();
           } else if(user.getPosition().equals("Lecture")){
               LectureSchedule lectureSchedule = new LectureSchedule(
                       "",lectureID,courseID,date
               );
               boolean isSave = lectureSheduleDAO.save(lectureSchedule);

               if(isSave) {
                   new Alert(Alert.AlertType.CONFIRMATION, "Lecture Schedule is save Successfully").show();
                   getAll();
                   lectureIdField.setText("");
                   courseIdField.setText("");
                   datePicker.setValue(null);
               }else{
                   new Alert(Alert.AlertType.ERROR, "Not Successfully ave please check details").show();
               }

           }

       }catch (Exception e){
           throw new Exception(e.getMessage());
       }
    }

    public void btnBackOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DashBoard.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) btnBack.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
