package RTS.Controller;

import java.util.List;

import RTS.Model.Model;
import RTS.Resource;
import RTS.View.View;
import javafx.application.Platform;

public class Controller {

    private final View view;
    private final Model model;
    private final List<Resource> resources;

    // Matrice fixe pour la carte
    private final int[][] mapLayout = {
        {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
        {1, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1},
        {0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1},
        {1, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1},
        {1, 0, 1, 0, 1, 1, 1, 0, 0, 0, 0, 0, 1},
        {1, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1},
        {1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0},
        {1, 0, 1, 0, 1, 1, 1, 0, 0, 0, 0, 0, 1},
        {1, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1},
        {1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1},
        {1, 0, 1, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0},
        {1, 0, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1, 1},
    };

    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;

        // Récupère les ressources depuis le modèle
        this.resources = model.getRessources();

        // Affiche la carte et les ressources au lancement
        Platform.runLater(() -> {
            displayMap();
            displayResources();
        });
    }

    // Afficher la carte basée sur la matrice fixe
    private void displayMap() {
        view.drawMap(mapLayout);
    }

    // Afficher les ressources
    private void displayResources() {
        view.displayResources(resources);
    }
}
