package Tema1;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class ExcursiiWindow extends Application {
    private final ExcursieService excursieService;
    private VBox vbox;
    private Stage primaryStage;

    public ExcursiiWindow(ExcursieService excursieService) {
        this.excursieService = excursieService;
    }

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        vbox = new VBox(10);

        Scene scene = new Scene(vbox, 400, 400);
        primaryStage.setTitle("Excursii");
        primaryStage.setScene(scene);
        primaryStage.show();

        reloadExcursii();

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> reloadExcursii())
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    public void reloadExcursii() {
        Platform.runLater(() -> {
            vbox.getChildren().clear();

            Button searchButton = new Button("Cautare Excursii");
            searchButton.setOnAction(event -> {
                SearchWindow searchWindow = new SearchWindow(excursieService);
                searchWindow.show();
            });
            vbox.getChildren().add(searchButton);

            Label titleLabel = new Label("Excursii Disponibile");
            vbox.getChildren().add(titleLabel);

            var excursii = excursieService.getAllExcursii();
            for (Excursie excursie : excursii) {
                Label excursieLabel = new Label(
                        excursie.getObiectiv() + " - Ora Plecare: " + excursie.getOraPlecare() + " - Locuri disponibile: " + excursie.getLocuriDisponibile()
                );

                if (excursie.getLocuriDisponibile() == 0) {
                    excursieLabel.setStyle("-fx-text-fill: red;");
                }

                vbox.getChildren().add(excursieLabel);

                Button rezervareButton = new Button("Rezerva");
                rezervareButton.setOnAction(event -> {
                    RezervareWindow rezervareWindow = new RezervareWindow(excursie, excursieService, this);
                    rezervareWindow.show();
                });
                vbox.getChildren().add(rezervareButton);
            }

            Button logoutButton = new Button("Logout");
            logoutButton.setOnAction(event -> {
                LoginView loginView = new LoginView(
                        new UserService(new UserRepository()),
                        excursieService
                );
                loginView.start(new Stage());
                primaryStage.close();
            });

            vbox.getChildren().add(logoutButton);
        });
    }
}


