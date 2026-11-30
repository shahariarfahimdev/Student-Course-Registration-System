package chap34;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class MyClassRegistered extends Stage {
    private final DBUtil db;
    private final String studentID;
    private final ListView<Course> list = new ListView<>();

    public MyClassRegistered(DBUtil db, String studentID) {
        this.db = db;
        this.studentID = studentID;
        Pane pane = new Pane();
        Label title = new Label("My Classes");
        title.setLayoutX(150); title.setLayoutY(20);
        list.setLayoutX(40); list.setLayoutY(60); list.setPrefSize(300, 250);
        Button add = new Button("Add");
        add.setLayoutX(40); add.setLayoutY(330);
        Button del = new Button("Delete");
        del.setLayoutX(150); del.setLayoutY(330);
        Button exit = new Button("Exit");
        exit.setLayoutX(260); exit.setLayoutY(330);
        pane.getChildren().addAll(title, list, add, del, exit);
        refresh();
        add.setOnAction(e -> { new Enroll(db, studentID).show(); close(); });
        del.setOnAction(e -> {
            Course c = list.getSelectionModel().getSelectedItem();
            if (c != null) DropClass.confirmDelete(db, studentID, c, this);
        });
        exit.setOnAction(e -> { closeDatabase(); close(); });
        setOnCloseRequest(e -> closeDatabase());
        setTitle("Course Registration | My Classes");
        setScene(new Scene(pane, 380, 400));
    }

    private void closeDatabase() {
        try { db.close(); } catch (Exception ignored) {}
    }

    public void refresh() {
        try { list.setItems(db.getMyCourses(studentID)); }
        catch (Exception e) { new Alert(Alert.AlertType.ERROR, "Unable to load courses.").showAndWait(); }
    }
}
