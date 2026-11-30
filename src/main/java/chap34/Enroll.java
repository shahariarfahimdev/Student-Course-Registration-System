package chap34;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class Enroll extends Stage {
    public Enroll(DBUtil db, String studentID) {
        Pane pane = new Pane();
        Label title = new Label("Available Courses");
        title.setLayoutX(130); title.setLayoutY(20);
        ListView<Course> list = new ListView<>();
        list.setLayoutX(40); list.setLayoutY(60); list.setPrefSize(300, 250);
        try { list.setItems(db.getAvailableCourses(studentID)); }
        catch (Exception e) { new Alert(Alert.AlertType.ERROR, "Unable to load available courses.").showAndWait(); }
        Button add = new Button("Add");
        add.setLayoutX(220); add.setLayoutY(330);
        Button cancel = new Button("Cancel");
        cancel.setLayoutX(80); cancel.setLayoutY(330);
        pane.getChildren().addAll(title, list, add, cancel);
        add.setOnAction(e -> {
            try {
                Course c = list.getSelectionModel().getSelectedItem();
                if (c != null) {
                    db.addCourse(studentID, c.getCourseID());
                    new MyClassRegistered(db, studentID).show();
                    close();
                }
            } catch (Exception ex) { new Alert(Alert.AlertType.ERROR, "Unable to enroll in course.").showAndWait(); }
        });
        cancel.setOnAction(e -> { new MyClassRegistered(db, studentID).show(); close(); });
        setOnCloseRequest(e -> { try { db.close(); } catch (Exception ignored) {} });
        setTitle("Course Registration | Enroll");
        setScene(new Scene(pane, 380, 400));
    }
}
