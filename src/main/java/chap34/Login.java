package chap34;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class Login extends Application {
    @Override
    public void start(Stage stage) {
        Pane pane = new Pane();
        Label lblID = new Label("MySQL user:");
        lblID.setLayoutX(40); lblID.setLayoutY(30);
        TextField txtID = new TextField();
        txtID.setLayoutX(130); txtID.setLayoutY(30);
        Label lblPass = new Label("Password:");
        lblPass.setLayoutX(40); lblPass.setLayoutY(70);
        PasswordField txtPass = new PasswordField();
        txtPass.setLayoutX(130); txtPass.setLayoutY(70);
        Label lblStudentID = new Label("Student ID:");
        lblStudentID.setLayoutX(40); lblStudentID.setLayoutY(110);
        TextField txtStudentID = new TextField();
        txtStudentID.setLayoutX(130); txtStudentID.setLayoutY(110);
        Button btnLogin = new Button("Login");
        btnLogin.setLayoutX(200); btnLogin.setLayoutY(160);
        Button btnExit = new Button("Exit");
        btnExit.setLayoutX(80); btnExit.setLayoutY(160);
        Label msg = new Label();
        msg.setLayoutX(40); msg.setLayoutY(210);
        msg.setStyle("-fx-text-fill:red;");
        pane.getChildren().addAll(lblID, txtID, lblPass, txtPass, lblStudentID, txtStudentID, btnLogin, btnExit, msg);
        btnLogin.setOnAction(e -> {
            DBUtil db = new DBUtil();
            try {
                db.connect(txtID.getText(), txtPass.getText());
                if (!db.studentExists(txtStudentID.getText().trim())) {
                    msg.setText("Student ID does not exist.");
                    db.close();
                    return;
                }
                new MyClassRegistered(db, txtStudentID.getText().trim()).show();
                stage.close();
            } catch (Exception ex) {
                try { db.close(); } catch (Exception ignored) {}
                msg.setText("Connection or database query failed.");
            }
        });
        btnExit.setOnAction(e -> stage.close());
        stage.setScene(new Scene(pane, 360, 260));
        stage.setTitle("Course Registration | Login");
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}
