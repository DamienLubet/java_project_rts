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

        // Mettre à jour l'affichage des ressources
        view.getAddResourceButton().setOnAction(event -> GetResource());

        // Action pour construire un bâtiment
        view.getBuildButton().setOnAction(event -> buildBuilding());

        // Action pour afficher les residents
        view.GetResidentButton().setOnAction(event -> displayResidents());
    }

    // Méthode pour afficher la carte
    private void displayMap() {
        System.out.println("Affichage de la carte...");
        model.getMap().printMap();
    }

    // Méthode pour ajouter une ressource
    private void GetResource() {
        System.out.println("Récupération de ressources...");
        model.getRessources(); // Exemple : ajouter 10 unités à la première ressource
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

    private void displayResidents() {
        System.out.println("Affichage des habitants...");
        StringBuilder resourcesText = new StringBuilder("Habitant :\n");
        model.getResidents().forEach(resident -> {
            resourcesText.append(resident.getName()).append(": live at").append(resident.getHome().getName()).append(": work at").append(resident.getWork().getName()).append("\n");
            System.out.println("Habitant : " + resident.getHome().getName());
        });
        view.getResourcesLabel().setText(resourcesText.toString());
    }
}
