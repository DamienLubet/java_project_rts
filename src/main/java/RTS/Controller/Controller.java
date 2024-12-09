package RTS.Controller;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import RTS.Model.Model;
import RTS.View.View;
import javafx.application.Platform;

public class Controller {

    private final View view;
    private final Model model;

    // Constructeur principal
    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;
        initializeController();
    }

    /* *********************************************************************
                             INITIALISATION
       ********************************************************************* */

    // Initialise le contrôleur et attache les éléments de la vue
    private void initializeController() {
        model.attach(view); // Attache la vue au modèle pour observer les mises à jour

        Platform.runLater(() -> {
            renderInitialView();
            attachEventListeners();
        });
    }

    // Rendu initial de la vue (carte, ressources, bâtiments)
    private void renderInitialView() {
        displayMap();
        displayResources();
        displayBuildings();
    }

    // Ajoute les écouteurs nécessaires pour les interactions utilisateur
    private void attachEventListeners() {
        view.addCanvasClickListener(model);
    }

    /* *********************************************************************
                              AFFICHAGE
       ********************************************************************* */

    // Afficher la carte
    private void displayMap() {
        view.drawMap(model.getMap());
    }

    // Afficher les ressources
    private void displayResources() {
        view.displayResources(model.getRessources());
    }

    // Afficher les bâtiments disponibles
    private void displayBuildings() {
        List<String> buildingImages = loadBuildingImages("/Sprites/Buildings");
        view.displayBuildings(buildingImages);
    }

    /* *********************************************************************
                             UTILITAIRES
       ********************************************************************* */

    // Charge dynamiquement les chemins des images des bâtiments
    private List<String> loadBuildingImages(String directoryPath) {
        List<String> imagePaths = new ArrayList<>();
        try {
            URL resource = getClass().getResource(directoryPath);
            if (resource != null) {
                File folder = new File(resource.toURI());
                if (folder.isDirectory()) {
                    File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".png"));
                    if (files != null) {
                        for (File file : files) {
                            imagePaths.add(directoryPath + "/" + file.getName());
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Erreur lors du chargement des images des bâtiments : " + e.getMessage());
        }
        return imagePaths;
    }
}
