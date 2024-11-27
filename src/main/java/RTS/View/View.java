package RTS.View;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class View {

    private Label resourcesLabel;
    private Button displayMapButton;
    private Button addResourceButton;
    private Button buildButton;
    private VBox layout;
    private Button getResidentButton;


    public View(Stage stage) {
        // Initialisation des éléments de l'interface utilisateur
        resourcesLabel = new Label("Ressources disponibles :");
        displayMapButton = new Button("Afficher la carte");
        addResourceButton = new Button("Afficher les ressources");
        buildButton = new Button("Construire un bâtiment");
        getResidentButton = new Button("Afficher les residents");


        // Mise en page
        layout = new VBox(10); // Espacement entre les éléments
        layout.getChildren().addAll(resourcesLabel, displayMapButton, addResourceButton, buildButton, getResidentButton);

        // Création de la scène et affichage
        Scene scene = new Scene(layout, 800, 800); // Largeur et hauteur de la fenêtre
        stage.setTitle("Menu de Gestion");
        stage.setScene(scene);
        stage.show();
    }

    // Getters pour les composants interactifs
    public Label getResourcesLabel() {
        return resourcesLabel;
    }

    public Button GetResidentButton() {
        return getResidentButton;
    }

    public Button getDisplayMapButton() {
        return displayMapButton;
    }

    public Button getAddResourceButton() {
        return addResourceButton;
    }

    public Button getBuildButton() {
        return buildButton;
    }
}
