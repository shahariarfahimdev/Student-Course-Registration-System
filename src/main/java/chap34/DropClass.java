package chap34;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class DropClass {
    public static void confirmDelete(DBUtil db, String studentID, Course c, MyClassRegistered parent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("Drop " + c.getCourseID() + "?");
        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try { db.deleteCourse(studentID, c.getCourseID()); parent.refresh(); }
            catch (Exception e) { new Alert(Alert.AlertType.ERROR, "Unable to drop course.").showAndWait(); }
        }
    }
}
