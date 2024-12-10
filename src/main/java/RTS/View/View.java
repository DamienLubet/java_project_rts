package RTS.View;

import java.util.List;

import RTS.Map;
import RTS.Model.Model;
import RTS.Resource;
import RTS.building.Building;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class View implements Observer {

    private final Canvas canvas;
    private final GraphicsContext gc;
    private final HBox resourceDisplay; // Section pour afficher les ressources
    private final HBox buildingDisplay; // Section pour afficher les bâtiments
    private final VBox buildingInfoDisplay; // Section pour les informations des bâtiments
    private String selectedBuilding = null; // Bâtiment sélectionné par l'utilisateur
    private final Image groundTile; // Image de la tuile "ground"
    private final StackPane rootPane;

    // Constructeur de la vue principale
    public View(Stage stage) {
        // Chargement de l'image de la tuile "ground"
        groundTile = new Image(getClass().getResource("/Sprites/Ground/grass.png").toExternalForm());

        // Initialisation du canvas
        canvas = new Canvas(800, 800);
        gc = canvas.getGraphicsContext2D();

        // Initialisation des sections d'affichage
        resourceDisplay = initHBox(
            "-fx-background-color: linear-gradient(to top, #1e3c72, #2a5298);" + // Dégradé bleu moderne
            " -fx-padding: 10px;" + 
            " -fx-border-color: #ffffff;" + // Bordure
            " -fx-border-width: 1px;" + 
            " -fx-border-radius: 20px;" + // Coins arrondis
            " -fx-background-radius: 20px;", 
            20
        );
        buildingDisplay = initHBox("-fx-background-color: linear-gradient(to bottom, #5a9bd4, #3c8dbc); -fx-padding: 10px; -fx-border-color: #ffffff; -fx-border-width: 0px;", 20);
        buildingInfoDisplay = initVBox("-fx-background-color: linear-gradient(to bottom, #444444, #222222); -fx-padding: 5px; -fx-border-color: #ffffff; -fx-border-width: 0px;", 10);

        // Mise en page principale
        BorderPane layout = new BorderPane();
        layout.setCenter(canvas);
        layout.setTop(resourceDisplay);
        layout.setBottom(buildingDisplay);
        layout.setLeft(buildingInfoDisplay);

        rootPane = new StackPane();
        rootPane.getChildren().add(layout);

        // Création de la scène principale
        Scene scene = new Scene(rootPane, 1200, 1200);
        stage.setTitle("Real Time Strategy Game");
        stage.setScene(scene);
        stage.setMinWidth(1000);
        stage.setMinHeight(1000);
        stage.show();
    }

    // Méthode utilitaire pour initialiser un HBox
    private HBox initHBox(String style, int spacing) {
        HBox hbox = new HBox(spacing);
        hbox.setStyle(style);
        hbox.setAlignment(javafx.geometry.Pos.CENTER); // Centrer le contenu
        return hbox;
    }

    // Méthode utilitaire pour initialiser un VBox
    private VBox initVBox(String style, int spacing) {
        VBox vbox = new VBox(spacing);
        vbox.setStyle(style);
        return vbox;
    }

/* *********************************************************************
                            GESTION DE LA MAP
       ********************************************************************* */  

    // Dessiner la carte avec les tuiles "ground"
    public void drawMap(Map map) {
        double tileSize = 40;

        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {
                // Dessiner la tuile "ground" pour chaque case
                gc.drawImage(groundTile, x * tileSize, y * tileSize);
            }
        }
        drawGrid(map.getWidth(), map.getHeight(), tileSize);
    }

    // Dessiner la grille de la carte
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

/* *********************************************************************
                            GESTION DES BÂTIMENTS
       ********************************************************************* */

    // Dessiner un bâtiment sur la carte
    public void drawBuilding(int x, int y, int width, int height, String buildingImagePath) {
        double tileSize = 40; // Taille d'une tuile
        String imagePath = getClass().getResource(buildingImagePath).toExternalForm();
        Image buildingImage = new Image(imagePath);

        gc.drawImage(buildingImage, x * tileSize, y * tileSize, width * tileSize, height * tileSize);
    }

    // Dessiner un bâtiment temporaire
    public void drawTemporaryBuilding(int x, int y, int width, int height) {
    double tileSize = 40; // Taille d'une tuile
    Image temporaryImage = new Image(getClass().getResource("/Sprites/Under_Construction.png").toExternalForm());

    // Dessiner une image temporaire redimensionnée
    gc.drawImage(temporaryImage, x * tileSize, y * tileSize, width * tileSize, height * tileSize);
    }

    // Effacer le bâtiment temporaire
    public void clearTemporaryBuilding(int x, int y, int width, int height) {
        double tileSize = 40; // Taille d'une tuile
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                gc.drawImage(groundTile, (x + i) * tileSize, (y + j) * tileSize);
            }
        }
    }
    

    // Afficher les bâtiments
    public void displayBuildings(List<String> buildingPaths) {
        Platform.runLater(() -> {
            buildingDisplay.getChildren().clear(); // Nettoyer les anciens éléments
    
            // Définir un conteneur avec un espacement uniforme
            buildingDisplay.setStyle("-fx-spacing: 10; -fx-alignment: center; -fx-padding: 10;"
                    + "-fx-background-color: linear-gradient(to bottom, #5a9bd4, #3c8dbc);");
    
            for (String path : buildingPaths) {
                // Chargement de l'image du bâtiment
                Image buildingImage = new Image(getClass().getResource(path).toExternalForm());
                javafx.scene.image.ImageView buildingView = new javafx.scene.image.ImageView(buildingImage);
                buildingView.setFitWidth(50); // Taille uniforme
                buildingView.setFitHeight(50);
    
                // Création d'un conteneur vertical pour chaque bâtiment
                VBox buildingContainer = new VBox(5); // Espacement vertical entre les éléments
                buildingContainer.setAlignment(javafx.geometry.Pos.CENTER); // Centrage des éléments
    
                // Nom du bâtiment
                String buildingName = path.substring(path.lastIndexOf("/") + 1, path.lastIndexOf("."));
                Label nameLabel = new Label(buildingName);
                nameLabel.setStyle("-fx-text-fill: white; -fx-font-size: 12px; -fx-background-color: rgba(0, 0, 0, 0.7);"
                        + " -fx-padding: 2px; -fx-border-radius: 5px; -fx-background-radius: 5px;");
                nameLabel.setVisible(false); // Masquer le nom au départ
    
                // Gestion du survol pour afficher le nom et agrandir l'image
                buildingView.setOnMouseEntered(event -> {
                    buildingView.setScaleX(1.1);
                    buildingView.setScaleY(1.1);
                    nameLabel.setVisible(true);
                });
                buildingView.setOnMouseExited(event -> {
                    buildingView.setScaleX(1.0);
                    buildingView.setScaleY(1.0);
                    nameLabel.setVisible(false);
                });
    
                // Ajout des éléments au conteneur
                buildingContainer.getChildren().addAll(buildingView, nameLabel);
    
                // Ajouter le conteneur à la HBox principale
                buildingDisplay.getChildren().add(buildingContainer);
    
                // Gestion du clic pour sélectionner un bâtiment
                buildingView.setOnMouseClicked(event -> enableBuildingSelection(path));
            }
        });
    }
    

    // Activer la sélection d'un bâtiment
    public void enableBuildingSelection(String buildingName) {
        this.selectedBuilding = buildingName;
    }

    // Mettre à jour le timer de construction d'un bâtiment
    public void updateBuildingTimer(Building building, int x, int y, int timeRemaining) {
    Platform.runLater(() -> {
        double tileSize = 40;
        StackPane timerPane = new StackPane();

        // Barre de progression pour la construction
        ProgressBar progressBar = new ProgressBar();
        progressBar.setStyle("-fx-accent: #5cb85c; -fx-background-color: rgba(255, 255, 255, 0.2);");
        progressBar.setPrefWidth(tileSize * building.getWidth());
        progressBar.setProgress(1.0); // Initialisé à 100%

        // Label pour afficher le temps restant
        Label timerLabel = new Label(timeRemaining + "s");
        timerLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");

        // Ajouter les éléments au StackPane
        timerPane.getChildren().addAll(progressBar, timerLabel);
        timerPane.setLayoutX(x * tileSize);
        timerPane.setLayoutY(y * tileSize);

        // Ajouter le timerPane au StackPane principal
        rootPane.getChildren().add(timerPane);

        // Mettre à jour le timer visuellement chaque seconde
        new Thread(() -> {
            while (building.getTimeToBuild() > 0) {
                try {
                    Thread.sleep(1000); // Pause de 1 seconde
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                final int updatedTimeRemaining = building.getTimeToBuild();
                final double progress = (double) updatedTimeRemaining / building.getTimeToBuild();

                Platform.runLater(() -> {
                    timerLabel.setText(updatedTimeRemaining + "s");
                    progressBar.setProgress(progress);
                });
            }

            // Supprimer le timer une fois la construction terminée
            Platform.runLater(() -> {
                rootPane.getChildren().remove(timerPane);
            });
        }).start();
    });
}


    public void addBuildingButton(Building building) {
    Platform.runLater(() -> {
        Button button = new Button(building.getName());
        button.setOnAction(event -> displayBuildingInfo(building));
        buildingInfoDisplay.getChildren().add(button);
    });
    }

    private void displayBuildingInfo(Building building) {
        Platform.runLater(() -> {
            buildingInfoDisplay.getChildren().clear(); // Nettoyer l'affichage précédent
    
            // Style pour le conteneur principal
            buildingInfoDisplay.setStyle("-fx-background-color: linear-gradient(to bottom, #444444, #222222);"
                    + " -fx-padding: 10px; -fx-border-color: #ffffff; -fx-border-width: 2px;"
                    + " -fx-border-radius: 5px; -fx-background-radius: 5px;");
    
            // Nom du bâtiment avec icône
            Image buildingIcon = new Image(getClass().getResource("/Sprites/Buildings/" + building.getName() + ".png").toExternalForm());
            javafx.scene.image.ImageView iconView = new javafx.scene.image.ImageView(buildingIcon);
            iconView.setFitWidth(25);
            iconView.setFitHeight(25);
            Label nameLabel = new Label("Nom : " + building.getName(), iconView);
            nameLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");
    
            // Informations sur les habitants et les travailleurs
            Label residentsLabel = new Label("Habitants : " + building.getNumberResident());
            residentsLabel.setStyle("-fx-text-fill: lightgray; -fx-font-size: 14px;");
            Label workersLabel = new Label("Travailleurs : " + building.getNumberWorker());
            workersLabel.setStyle("-fx-text-fill: lightgray; -fx-font-size: 14px;");
    
            // Organisation des éléments dans un VBox
            VBox infoBox = new VBox(10, nameLabel, residentsLabel, workersLabel);
            infoBox.setStyle("-fx-alignment: center-left; -fx-padding: 10px;");
    
            buildingInfoDisplay.getChildren().add(infoBox);
        });
    }
    

/* *********************************************************************
                            GESTION DES RESSOURCES
       ********************************************************************* */

    // Afficher les ressources
    public void displayResources(List<Resource> resources) {
        resourceDisplay.getChildren().clear();
        for (Resource resource : resources) {
            Image icon = new Image(resource.getIconPath());
            javafx.scene.image.ImageView iconView = new javafx.scene.image.ImageView(icon);
            iconView.setFitWidth(32);
            iconView.setFitHeight(32);

            ProgressBar resourceBar = new ProgressBar();
            resourceBar.setProgress(Math.min(1.0, resource.getQuantity() / 1000.0));
            resourceBar.setStyle("-fx-accent: #5cb85c;");

            Label label = new Label(resource.getName() + ": " + resource.getQuantity());
            label.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");

            VBox resourceBox = new VBox(5, iconView, resourceBar, label);
            resourceBox.setStyle("-fx-alignment: center;");
            resourceDisplay.getChildren().add(resourceBox);
        }
    }

    public void showInsufficientResourcesAlert(String buildingName) {
        Platform.runLater(() -> {
            // Créer une nouvelle fenêtre (Stage)
            Stage alertStage = new Stage();
            alertStage.setTitle("Ressources insuffisantes");
    
            // Message d'alerte
            Label alertLabel = new Label("Vous n'avez pas assez de ressources pour construire : " + buildingName);
            alertLabel.setStyle("-fx-text-fill: black; -fx-font-size: 14px; -fx-padding: 10px;");
    
            // Bouton "Ok" pour fermer la fenêtre
            Button okButton = new Button("Ok");
            okButton.setStyle("-fx-background-color: #5cb85c; -fx-text-fill: white; -fx-font-size: 14px;");
            okButton.setOnAction(event -> alertStage.close());
    
            // Organisation des éléments dans un VBox
            VBox alertBox = new VBox(10, alertLabel, okButton);
            alertBox.setStyle("-fx-padding: 20px; -fx-alignment: center; -fx-border-color: #cccccc; -fx-border-width: 2px;"
                    + "-fx-background-color: #f9f9f9; -fx-border-radius: 5px; -fx-background-radius: 5px;");
            
            // Ajouter le VBox dans une Scene
            Scene alertScene = new Scene(alertBox, 600, 150);
            alertStage.setScene(alertScene);
    
            // Afficher la fenêtre
            alertStage.showAndWait();
        });
    }
    

/* *********************************************************************
                            EVENT_LISTENERS
       ********************************************************************* */    
    // Ajouter un écouteur de clic sur le canvas
    public void addCanvasClickListener(Model model) {
        canvas.setOnMouseClicked(event -> {
            if (selectedBuilding != null) {
                int tileSize = 40;
                int x = (int) (event.getX() / tileSize);
                int y = (int) (event.getY() / tileSize);
        
                String buildingName = selectedBuilding.substring(selectedBuilding.lastIndexOf("/") + 1, selectedBuilding.lastIndexOf("."));

                try {
                    Building building = model.build(buildingName, x, y);
                    if(building == null){
                        showInsufficientResourcesAlert(buildingName);
                        return; // Arreter la construction si les ressources sont insuffisantes
                    }
                    model.startBuildingConstruction(building, x, y, this);
        
                    // Mettre à jour les ressources affichées
                    displayResources(model.getRessources());
        
                    System.out.println("Building " + buildingName + " added successfully at (" + x + ", " + y + ")");
                } catch (Exception e) {
                    System.err.println("Error building " + buildingName + ": " + e.getMessage());
                }
        
                selectedBuilding = null;
            }
        });        
    }


/* *********************************************************************
                            OBSERVATEUR
       ********************************************************************* */
    @Override
    public void update(Model model) {
            // Mettre à jour l'affichage des ressources
            displayResources(model.getRessources());
    }
}
