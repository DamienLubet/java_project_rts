package RTS.Controller;

import RTS.Model.Model;
import RTS.View.View;

public class Controller {

    private final View view;
    private final Model model;

    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;
        initializeViewActions();
    }

    // Initialise les actions des boutons
    private void initializeViewActions() {
        // Action pour afficher la carte
        view.getDisplayMapButton().setOnAction(event -> displayMap());

        // Action pour ajouter une ressource
        view.getAddResourceButton().setOnAction(event -> addResource());

        // Action pour construire un bâtiment
        view.getBuildButton().setOnAction(event -> buildBuilding());
    }

    // Méthode pour afficher la carte
    private void displayMap() {
        System.out.println("Affichage de la carte...");
        model.getMap().printMap();
    }

    // Méthode pour ajouter une ressource
    private void addResource() {
        System.out.println("Ajout de ressources...");
        model.getRessources().get(0).addAmount(10); // Exemple : ajouter 10 unités à la première ressource
        updateResourcesLabel();
    }

    // Méthode pour construire un bâtiment
    private void buildBuilding() {
        System.out.println("Construction d'un bâtiment...");
        // Exemple de bâtiment ajouté avec des coordonnées fixes
        try {
            model.build("WoodenCabin", 2, 2); // Nom et coordonnées du bâtiment
            System.out.println("Bâtiment construit avec succès !");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Méthode pour mettre à jour l'affichage des ressources
    private void updateResourcesLabel() {
        StringBuilder resourcesText = new StringBuilder("Ressources disponibles :\n");
        model.getRessources().forEach(resource -> 
            resourcesText.append(resource.getName()).append(": ").append(resource.getQuantity()).append("\n")
        );
        view.getResourcesLabel().setText(resourcesText.toString());
    }
}
