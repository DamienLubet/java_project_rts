package RTS.View;

import java.util.List;

import RTS.Model.Model;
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
    private final HBox buildingDisplay; // Section pour afficher les bâtiments
    private String selectedBuilding = null;

    public View(Stage stage) {
        // Initialisation du canvas
        canvas = new Canvas(600, 600);
        gc = canvas.getGraphicsContext2D();

        // Barre pour les ressources en bas
        resourceDisplay = new HBox(20);
        resourceDisplay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5); -fx-padding: 10px;");

        // Barre pour les bâtiments en haut
        buildingDisplay = new HBox(20);
        buildingDisplay.setStyle("-fx-background-color: rgba(50, 50, 50, 0.8); -fx-padding: 10px;");

        // Mise en page principale
        BorderPane layout = new BorderPane();
        layout.setCenter(canvas);
        layout.setTop(resourceDisplay);
        layout.setBottom(buildingDisplay);

        // Création de la scène
        Scene scene = new Scene(layout, 800, 750);
        stage.setTitle("Real Time Strategy Game");
        stage.setScene(scene);
        stage.setMinWidth(700);
        stage.setMinHeight(900);
        stage.show();
    }

    public void drawMap(int[][] mapLayout) {
        String[] tilePaths = {
            "/Sprites/Ground/grass.png",
            "/Sprites/Ground/sand.png"
        };

        double tileSize = 40;

        for (int y = 0; y < mapLayout.length; y++) {
            for (int x = 0; x < mapLayout[y].length; x++) {
                int terrainType = mapLayout[y][x];
                String tilePath = getClass().getResource(tilePaths[terrainType]).toExternalForm();
                Image tileImage = new Image(tilePath);
                gc.drawImage(tileImage, x * tileSize, y * tileSize);
            }
        }
        drawGrid(mapLayout[0].length, mapLayout.length, tileSize);
    }

    private void drawGrid(int width, int height, double tileSize) {
        gc.setStroke(Color.LIGHTGRAY);
        gc.setLineWidth(0.5);

        for (int x = 0; x <= width * tileSize; x += tileSize) {
            gc.strokeLine(x, 0, x, height * tileSize);
        }
        for (int y = 0; y <= height * tileSize; y += tileSize) {
            gc.strokeLine(0, y, width * tileSize, y);
        }
    }

    public void displayResources(List<Resource> resources) {
        resourceDisplay.getChildren().clear();
        for (Resource resource : resources) {
            Image icon = new Image(resource.getIconPath());
            javafx.scene.image.ImageView iconView = new javafx.scene.image.ImageView(icon);
            iconView.setFitWidth(32);
            iconView.setFitHeight(32);

            Label label = new Label(resource.getName() + ": " + resource.getQuantity());
            label.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");

            HBox resourceBox = new HBox(10, iconView, label);
            resourceBox.setStyle("-fx-alignment: center;");
            resourceDisplay.getChildren().add(resourceBox);
        }
    }

    public void displayBuildings(List<String> buildingPaths) {
        buildingDisplay.getChildren().clear();
        for (String path : buildingPaths) {
            Image buildingImage = new Image(getClass().getResource(path).toExternalForm());
            javafx.scene.image.ImageView buildingView = new javafx.scene.image.ImageView(buildingImage);
            buildingView.setFitWidth(40);
            buildingView.setFitHeight(40);

            buildingView.setOnMouseClicked(event -> enableBuildingSelection(path));
            buildingDisplay.getChildren().add(buildingView);
        }
    }

    public void enableBuildingSelection(String buildingName) {
        this.selectedBuilding = buildingName;
    }

    public void addCanvasClickListener(Model model) {
        canvas.setOnMouseClicked(event -> {
            if (selectedBuilding != null) {
                int tileSize = 60;
                int x = (int) (event.getX() / tileSize);
                int y = (int) (event.getY() / tileSize);
                System.out.println("Building name = " + selectedBuilding);
                String buildingName = selectedBuilding.substring(selectedBuilding.lastIndexOf("/") + 1, selectedBuilding.lastIndexOf("."));
                    model.build(buildingName, x, y);
                    drawMap(model.getMap().getMapLayout());
                    selectedBuilding = null;
            }
        });
    }
}
