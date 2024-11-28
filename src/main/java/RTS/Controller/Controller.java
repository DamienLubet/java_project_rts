package RTS.Controller;

import RTS.Model.Model;
import RTS.View.View;



public class Controller {

    private final View view;
    private final Model model;

    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;

        // Affiche la carte immédiatement après l'initialisation
        displayMap();

        // Ajout des actions pour les boutons
        initializeButtonActions();
    }

    // Méthode pour afficher la carte
    private void displayMap() {
        System.out.println("Affichage de la carte...");
        int mapWidth = 25;
        int mapHeight = 25;
        String tilePath = getClass().getResource("/Sprites/grass.png").toExternalForm();

        view.drawMap(mapWidth, mapHeight, tilePath);
    }

    // Initialisation des actions pour les boutons
    private void initializeButtonActions() {
        view.getBuildButton().setOnAction(event -> buildBuilding());
        view.getAddResidentButton().setOnAction(event -> addResident());
        view.getShowResourcesButton().setOnAction(event -> showResources());
    }

    private void buildBuilding() {
        System.out.println("Construire un bâtiment");
    }

    private void addResident() {
        System.out.println("Ajouter un habitant");
    }

    private void showResources() {
        System.out.println("Afficher les ressources");
    }
}
