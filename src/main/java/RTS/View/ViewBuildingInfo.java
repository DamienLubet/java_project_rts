package RTS.View;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

import javafx.geometry.Pos;

public class ViewBuildingInfo {
    private final Stage infoStage;
    private final VBox root;
    private final Label nameLabel;
    private final Label residentsLabel;
    private final Label workersLabel;
    private final Button incrementResidentsButton;
    private final Button decrementResidentsButton;
    private final Button incrementWorkersButton;
    private final Button decrementWorkersButton;
    private final Button deleteButton;
    private final Button closeButton;

    public ViewBuildingInfo(String buildingName, int numberResident, int numberWorker) {
        infoStage = new Stage();
        root = new VBox(15); // Espacement entre les éléments
        root.setStyle("-fx-padding: 25px; -fx-alignment: center; " +
                      "-fx-border-color: #cccccc; -fx-border-width: 2px; " +
                      "-fx-background-color: linear-gradient(to bottom, #ffffff, #e6e6e6); " +
                      "-fx-border-radius: 10px; -fx-background-radius: 10px;");
        Scene scene = new Scene(root, 350, 350);
        infoStage.setScene(scene);
        infoStage.setTitle("Détails du bâtiment");

        // Titre du bâtiment
        nameLabel = new Label(buildingName);
        nameLabel.setStyle("-fx-text-fill: #333333; -fx-font-size: 18px; -fx-font-weight: bold;");

        // Section Résidents
        residentsLabel = new Label("Residents : " + numberResident);
        residentsLabel.setStyle("-fx-text-fill: #555555; -fx-font-size: 14px;");
        incrementResidentsButton = new Button("+");
        decrementResidentsButton = new Button("-");
        styleButton(incrementResidentsButton, "#5cb85c");
        styleButton(decrementResidentsButton, "#d9534f");

        HBox residentsControls = new HBox(10, decrementResidentsButton, residentsLabel, incrementResidentsButton);
        residentsControls.setAlignment(Pos.CENTER);

        // Section Travailleurs
        workersLabel = new Label("Workers : " + numberWorker);
        workersLabel.setStyle("-fx-text-fill: #555555; -fx-font-size: 14px;");
        incrementWorkersButton = new Button("+");
        decrementWorkersButton = new Button("-");
        styleButton(incrementWorkersButton, "#5cb85c");
        styleButton(decrementWorkersButton, "#d9534f");

        HBox workersControls = new HBox(10, decrementWorkersButton, workersLabel, incrementWorkersButton);
        workersControls.setAlignment(Pos.CENTER);

        // Boutons Supprimer et Fermer
        deleteButton = new Button("Supprimer le bâtiment");
        deleteButton.setStyle("-fx-background-color: #f0ad4e; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 5px 15px; -fx-border-radius: 5px; -fx-background-radius: 5px;");

        closeButton = new Button("Fermer");
        styleButton(closeButton, "#d9534f");
        closeButton.setOnAction(event -> infoStage.close());

        // Ajout des éléments au conteneur principal
        root.getChildren().addAll(nameLabel, residentsControls, workersControls, deleteButton, closeButton);
    }

    public void show() {
        infoStage.show();
    }

    public void close() {
        infoStage.close();
    }

    private void styleButton(Button button, String color) {
        button.setStyle("-fx-background-color: " + color + "; " +
                        "-fx-text-fill: white; -fx-font-size: 14px; " +
                        "-fx-padding: 5px 10px; -fx-border-radius: 5px; -fx-background-radius: 5px;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: derive(" + color + ", 20%); -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 5px 10px; -fx-border-radius: 5px; -fx-background-radius: 5px;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 5px 10px; -fx-border-radius: 5px; -fx-background-radius: 5px;"));
    }


    /* *********************************************************************
                            EVENT_LISTENERS
       ********************************************************************* */   

    public void deleteButtonAction(EventHandler<ActionEvent> event) {
        deleteButton.setOnAction(event);
    }

    public void closeButtonAction(EventHandler<ActionEvent> event) {
        closeButton.setOnAction(event);
    }

    public void incrementResidents(EventHandler<ActionEvent> event) {
        incrementResidentsButton.setOnAction(event);
    }

    public void decrementResidents(EventHandler<ActionEvent> event) {
        decrementResidentsButton.setOnAction(event);
    }

    public void incrementWorkers(EventHandler<ActionEvent> event) {
        incrementWorkersButton.setOnAction(event);
    }

    public void decrementWorkers(EventHandler<ActionEvent> event) {
        decrementWorkersButton.setOnAction(event);
    }


    /* *********************************************************************
                        UPDATE_VIEW_BUILDING_INFO
       ********************************************************************* */

    public void update(int numberResident, int numberWorker) {
        residentsLabel.setText("Residents : " + numberResident);
        workersLabel.setText("Workers : " + numberWorker);
    }
}
