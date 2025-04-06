package Tema1;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {

        UserRepository userRepository = new UserRepository();
        ExcursieRepository excursieRepository = new ExcursieRepository();


        UserService userService = new UserService(userRepository);
        ExcursieService excursieService = new ExcursieService(excursieRepository);

        LoginView loginView = new LoginView(userService, excursieService);
        loginView.start(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
