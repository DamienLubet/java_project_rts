package RTS.View;

import java.util.List;

import RTS.Resource;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class View {

    private final Canvas canvas;
    private final GraphicsContext gc;
    private final HBox resourceDisplay; // Section pour afficher les ressources

    public View(Stage stage) {
        // Initialisation du canvas
        canvas = new Canvas(790, 710); 
        gc = canvas.getGraphicsContext2D();

        // Barre pour les ressources en bas
        resourceDisplay = new HBox(20);
        resourceDisplay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5); -fx-padding: 10px;");

        // Mise en page principale
        BorderPane layout = new BorderPane();
        layout.setCenter(canvas);
        layout.setBottom(resourceDisplay);

        // Création de la scène
        Scene scene = new Scene(layout, 800, 750);
        stage.setTitle("Real Time Strategy Game");
        stage.setScene(scene);
        stage.setMinWidth(800);
        stage.setMinHeight(750);
        stage.show();
    }

    // Méthode pour dessiner la carte en fonction d'une matrice fixe
    public void drawMap(int[][] mapLayout) {
        String[] tilePaths = {
            "/Sprites/Ground/grass.png", // 0
            "/Sprites/Ground/sand.png"  // 1
        };

        double tileSize = 60; // Taille des tuiles en pixels

        for (int y = 0; y < mapLayout.length; y++) {
            for (int x = 0; x < mapLayout[y].length; x++) {
                int terrainType = mapLayout[y][x];
                String tilePath = getClass().getResource(tilePaths[terrainType]).toExternalForm();
                Image tileImage = new Image(tilePath);
                gc.drawImage(tileImage, x * tileSize, y * tileSize);
            }
        }
        drawGrid(mapLayout[0].length, mapLayout.length, tileSize); // Dessine la grille
    }

    // Méthode pour dessiner une grille sur la carte
    private void drawGrid(int width, int height, double tileSize) {
        gc.setStroke(Color.LIGHTGRAY);
        gc.setLineWidth(0.5);

        for (int x = 0; x <= width * tileSize; x += tileSize) {
            gc.strokeLine(x, 0, x, height * tileSize); // Lignes verticales
        }
        for (int y = 0; y <= height * tileSize; y += tileSize) {
            gc.strokeLine(0, y, width * tileSize, y); // Lignes horizontales
        }
    }

    // Méthode pour afficher les ressources
    public void displayResources(List<Resource> resources) {
        resourceDisplay.getChildren().clear();
        for (Resource resource : resources) {
            Image icon = new Image(resource.getIconPath());
            javafx.scene.image.ImageView iconView = new javafx.scene.image.ImageView(icon);
            iconView.setFitWidth(32);
            iconView.setFitHeight(32);

            Label label = new Label(resource.getName() + ": " + resource.getQuantity());
            label.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");

            HBox resourceBox = new HBox(10, iconView, label); // Espacement entre icône et texte
            resourceBox.setStyle("-fx-alignment: center;");
            resourceDisplay.getChildren().add(resourceBox);
        }
    }
}
