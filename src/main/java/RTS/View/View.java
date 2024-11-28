package RTS.View;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class View {

    private final Canvas canvas; // Canvas pour dessiner la carte
    private final GraphicsContext gc; // Contexte graphique pour dessiner sur le canvas
    private final Button buildButton; // Bouton "Construire un bâtiment"
    private final Button addResidentButton; // Bouton "Ajouter un habitant"
    private final Button showResourcesButton; // Bouton "Afficher les ressources"

    public View(Stage stage) {
        // Initialisation du canvas (taille fixe pour la fenêtre)
        canvas = new Canvas(800, 800);
        gc = canvas.getGraphicsContext2D();

        // Création des boutons
        buildButton = new Button("Construire un bâtiment");
        addResidentButton = new Button("Ajouter un habitant");
        showResourcesButton = new Button("Afficher les ressources");

        // Mise en page pour les boutons
        HBox buttonLayout = new HBox(10); // Espacement de 10 pixels entre les boutons
        buttonLayout.getChildren().addAll(buildButton, addResidentButton, showResourcesButton);

        // Mise en page principale
        BorderPane layout = new BorderPane();
        layout.setCenter(canvas); // La carte au centre
        layout.setBottom(buttonLayout); // Les boutons en bas

        // Création de la scène et affichage
        Scene scene = new Scene(layout, 800, 850); // Dimensions de la fenêtre ajustées pour inclure les boutons
        stage.setTitle("Carte du Jeu");
        stage.setScene(scene);
        stage.show();
    }

    // Méthode pour dessiner une carte avec des tuiles
    public void drawMap(int width, int height, String tilePath) {
        // Charge l'image des tuiles
        Image tileImage = new Image(tilePath);
        double tileSize = 32; // Taille des tuiles en pixels (32x32 par défaut)

        // Boucle pour dessiner les tuiles
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                gc.drawImage(tileImage, x * tileSize, y * tileSize);
            }
        }
    }

    // Getters pour accéder aux boutons dans le contrôleur
    public Button getBuildButton() {
        return buildButton;
    }

    public Button getAddResidentButton() {
        return addResidentButton;
    }

    public Button getShowResourcesButton() {
        return showResourcesButton;
    }
}
