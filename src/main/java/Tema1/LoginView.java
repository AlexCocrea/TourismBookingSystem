package Tema1;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView extends Application {
    private final UserService userService;
    private final ExcursieService excursieService;

    public LoginView(UserService userService, ExcursieService excursieService) {
        this.userService = userService;
        this.excursieService = excursieService;
    }

    @Override
    public void start(Stage primaryStage) {
        TextField usernameField = new TextField();
        PasswordField passwordField = new PasswordField();
        Button loginButton = new Button("Login");

        loginButton.setOnAction(event -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            if (userService.login(username, password)) {
                ExcursiiWindow excursiiWindow = new ExcursiiWindow(excursieService);
                excursiiWindow.start(primaryStage);
                LoggerManager.log("Utilizator logat cu succes!");
            } else {
                System.out.println("Login invalid");
            }
        });

        VBox vbox = new VBox(10, usernameField, passwordField, loginButton);
        Scene scene = new Scene(vbox, 300, 200);
        primaryStage.setTitle("Login");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
