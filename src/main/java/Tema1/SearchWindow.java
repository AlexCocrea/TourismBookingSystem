package Tema1;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SearchWindow {

    private ExcursieService excursieService;

    public SearchWindow(ExcursieService excursieService) {
        this.excursieService = excursieService;
    }

    public void show() {
        Stage stage = new Stage();
        VBox vbox = new VBox(10);

        Label titleLabel = new Label("Cautare Excursii");
        vbox.getChildren().add(titleLabel);

        Label obiectivLabel = new Label("Introduceti obiectivul turistic:");
        TextField obiectivField = new TextField();
        vbox.getChildren().addAll(obiectivLabel, obiectivField);

        Label intervalLabel = new Label("Introduceti intervalul de plecare (ex. 10:00-12:00):");
        TextField intervalField = new TextField();
        vbox.getChildren().addAll(intervalLabel, intervalField);

        Button searchButton = new Button("Cautare");
        searchButton.setOnAction(event -> {
            String obiectiv = obiectivField.getText();
            String interval = intervalField.getText();
            searchExcursii(obiectiv, interval);
        });
        vbox.getChildren().add(searchButton);

        Scene scene = new Scene(vbox, 400, 400);
        stage.setTitle("Cautare Excursii");
        stage.setScene(scene);
        stage.show();
    }

    private void searchExcursii(String obiectiv, String interval) {
        String[] parts = interval.split("-");
        LocalTime startTime = LocalTime.parse(parts[0].trim(), DateTimeFormatter.ofPattern("HH:mm"));
        LocalTime endTime = LocalTime.parse(parts[1].trim(), DateTimeFormatter.ofPattern("HH:mm"));

        var excursii = excursieService.searchExcursii(obiectiv, startTime, endTime);

        showResults(excursii);
    }

    private void showResults(Iterable<Excursie> excursii) {
        Stage resultStage = new Stage();
        VBox vbox = new VBox(10);
        Label resultTitle = new Label("Rezultate Cautare:");
        vbox.getChildren().add(resultTitle);

        for (Excursie excursie : excursii) {
            Label excursieLabel = new Label(
                    excursie.getObiectiv() + " - Firma: " + excursie.getFirmaTransport() + " - Preț: " + excursie.getPret() +
                            " - Ora Plecare: " + excursie.getOraPlecare() + " - Locuri disponibile: " + excursie.getLocuriDisponibile()
            );
            vbox.getChildren().add(excursieLabel);
        }

        Scene resultScene = new Scene(vbox, 400, 400);
        resultStage.setTitle("Rezultate Cautare");
        resultStage.setScene(resultScene);
        resultStage.show();
    }
}
