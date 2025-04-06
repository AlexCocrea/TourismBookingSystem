package Tema1;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RezervareWindow extends Stage {
    private Excursie excursie;
    private ExcursieService excursieService;

    public RezervareWindow(Excursie excursie, ExcursieService excursieService) {
        this.excursie = excursie;
        this.excursieService = excursieService;

        VBox vbox = new VBox(10);

        Label titleLabel = new Label("Rezervare pentru " + excursie.getObiectiv());
        TextField numeField = new TextField();
        numeField.setPromptText("Nume client");

        TextField telefonField = new TextField();
        telefonField.setPromptText("Numar telefon");

        TextField bileteField = new TextField();
        bileteField.setPromptText("Numar bilete");

        Button confirmaButton = new Button("Confirma rezervarea");
        confirmaButton.setOnAction(e -> {
            String nume = numeField.getText();
            String telefon = telefonField.getText();
            int nrBilete = Integer.parseInt(bileteField.getText());

            excursieService.rezervaLocuri(excursie.getId(), nume, telefon, nrBilete);
            this.close();
        });

        vbox.getChildren().addAll(titleLabel, numeField, telefonField, bileteField, confirmaButton);

        Scene scene = new Scene(vbox, 300, 200);
        this.setTitle("Rezervare Excursie");
        this.setScene(scene);
    }
}