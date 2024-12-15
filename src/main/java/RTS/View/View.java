package RTS.View;

import java.util.List;
import java.util.Queue;

import javax.management.modelmbean.ModelMBean;

import RTS.Map;
import RTS.Resident;
import RTS.Resource;
import RTS.Game.GameManager;
import RTS.Game.Ticket;
import RTS.building.Building;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

public class View implements Observer {

    private Canvas canvas;
    private final GraphicsContext gc;
    private final HBox resourceDisplay; // Section pour afficher les ressources
    private final HBox buildingDisplay; // Section pour afficher les bâtiments
    private String selectedBuilding = null; // Bâtiment sélectionné par l'utilisateur
    private int tileSize = 40; 
    private final Image groundTile; // Image de la tuile "ground"
    private final StackPane rootPane;

    // Scènes pour les informations des bâtiments
    private Stage infoStage;
    private VBox root;
    private Scene scene;
    private Label nameLabel;
    private Label residentsLabel;
    private Label workersLabel;
    private Button incrementResidentsButton;
    private Button decrementResidentsButton;
    private Button incrementWorkersButton;
    private Button decrementWorkersButton;
    private Button deleteButton;
    private Button closeButton;
    private HBox residentsControls;
    private HBox workersControls;


    // Variables pour le dessin des bâtiments temporaires
    private int previousX = -1;
    private int previousY = -1;
    private int previousWidth = -1;
    private int previousHeight = -1;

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
        // Mise en page principale
        BorderPane layout = new BorderPane();
        layout.setCenter(canvas);
        layout.setTop(resourceDisplay);
        layout.setBottom(buildingDisplay);

        rootPane = new StackPane();
        rootPane.getChildren().add(layout);

        // Création de la scène principale
        Scene scene = new Scene(rootPane, 1200, 1000);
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
        // Effacer tout le canvas avant de redessiner
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Parcourir la carte et dessiner les tuiles
        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {
                gc.drawImage(groundTile, x * tileSize, y * tileSize, tileSize, tileSize);
            }
        }
    }    


/* *********************************************************************
                            GESTION DES BÂTIMENTS
       ********************************************************************* */

    // Dessiner un bâtiment sur la carte
    public void drawBuilding(int x, int y, int width, int height, String buildingImagePath) {
     
        String imagePath = getClass().getResource(buildingImagePath).toExternalForm();
        Image buildingImage = new Image(imagePath);

        gc.drawImage(buildingImage, x * tileSize, y * tileSize, width * tileSize, height * tileSize);
        
    }

    public void drawTemporaryBuilding(int x, int y, int width, int height) {
        Image temporaryImage = new Image(getClass().getResource("/Sprites/Under_Construction.png").toExternalForm());
        // Dessiner une image temporaire redimensionnée
        gc.drawImage(temporaryImage, x * tileSize, y * tileSize, width * tileSize, height * tileSize);
        previousX = -1;
        previousY = -1;
        previousWidth = -1;
        previousHeight = -1;
    }

    public void drawTransparentBuilding(int x, int y, int width, int height, String buildingImagePath) {
        Platform.runLater(() -> {
            // Effacer la position précédente si elle existe
            if (previousX != -1 && previousY != -1) {
                for (int i = 0; i < width; i++) {
                    for (int j = 0; j < height; j++) {
                        int tileX = previousX + i;
                        int tileY = previousY + j;
                        gc.drawImage(groundTile, tileX * tileSize, tileY * tileSize, tileSize, tileSize);
                    }
                }
            }
            Image buildingImage = new Image(getClass().getResource(buildingImagePath).toExternalForm());
    
            // Dessiner le bâtiment transparent
            gc.setGlobalAlpha(0.5); // Définir l'opacité à 50%
            gc.drawImage(buildingImage, x * tileSize, y * tileSize, width * tileSize, height * tileSize);
            gc.setGlobalAlpha(1.0); // Réinitialiser l'opacité à 100%
    
            // Mettre à jour la position précédente
            previousX = x;
            previousY = y;
            previousWidth = width;
            previousHeight = height;
        });
    }

    public void clearTransparentBuilding() {
        Platform.runLater(() -> {
            if (previousX != -1 && previousY != -1) {
                for (int i = 0; i < previousWidth; i++) {
                    for (int j = 0; j < previousHeight; j++) {
                        int tileX = previousX + i;
                        int tileY = previousY + j;
                        gc.drawImage(groundTile, tileX * tileSize, tileY * tileSize, tileSize, tileSize);
                    }
                }
                previousX = -1;
                previousY = -1;
                previousWidth = -1;
                previousHeight = -1;
            }
        });
    }

    public void deleteBuildingImage(int x, int y, int width, int height) {
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                int tileX = x + i;
                int tileY = y + j;
                gc.clearRect(tileX * tileSize, tileY * tileSize, tileSize, tileSize);
                gc.drawImage(groundTile, tileX * tileSize, tileY * tileSize, tileSize, tileSize);
            }
        }
    }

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
                buildingView.setFitWidth(50); 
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
    
    public void enableBuildingSelection(String buildingName) {
        System.out.println("Building selected: " + buildingName);
        this.selectedBuilding = buildingName;
        if(previousX != -1){
            clearTransparentBuilding();
        }
    }

    // Initialiser les informations sur le bâtiment
    public void initializeBuildingInfo(String buildingName, int numberResident, int numberWorker) {
        infoStage = new Stage();
        root = new VBox(10); // Conteneur racine
        root.setStyle("-fx-padding: 20px; -fx-alignment: center; -fx-border-color: #cccccc; -fx-border-width: 2px;"
                + "-fx-background-color: #f9f9f9; -fx-border-radius: 5px; -fx-background-radius: 5px;");
        scene = new Scene(root, 300, 300);
        infoStage.setScene(scene);
        infoStage.setTitle("Information sur le bâtiment");
        
        root.getChildren().clear();

        
        // Contenu des informations
        nameLabel = new Label(buildingName);
        nameLabel.setStyle("-fx-text-fill: black; -fx-font-size: 16px; -fx-font-weight: bold;");

        // Résidents
        residentsLabel = new Label("Residents : " + numberResident);
        residentsLabel.setStyle("-fx-text-fill: gray; -fx-font-size: 14px;");
        incrementResidentsButton = new Button("+");
        decrementResidentsButton = new Button("-");

        residentsControls = new HBox(10, decrementResidentsButton, residentsLabel, incrementResidentsButton);
        residentsControls.setAlignment(Pos.CENTER);

        // Travailleurs
        workersLabel = new Label("Workers : " + numberWorker);
        workersLabel.setStyle("-fx-text-fill: gray; -fx-font-size: 14px;");
        incrementWorkersButton = new Button("+");
        decrementWorkersButton = new Button("-");

        workersControls = new HBox(10, decrementWorkersButton, workersLabel, incrementWorkersButton);
        workersControls.setAlignment(Pos.CENTER);

        // Bouton pour supprimer le bâtiment
        deleteButton = new Button("Delete Building");
        deleteButton.setStyle("-fx-background-color: #f0ad4e; -fx-text-fill: white;");

        // Bouton pour fermer la fenêtre
        closeButton = new Button("Close");
        closeButton.setStyle("-fx-background-color: #d9534f; -fx-text-fill: white;");
        closeButton.setOnAction(event -> infoStage.close());

        // Ajouter les éléments au conteneur
        root.getChildren().addAll(nameLabel, residentsControls, workersControls, deleteButton, closeButton);
    }

    public void showBuildingInformation(){
        infoStage.show();
    }

    public void resetBuildingInformation(){
        root.getChildren().clear();
    }

    public void closeBuildingInformation(){
        infoStage.close();
    }


    public String getSelectedBuilding() {
        return selectedBuilding;
    }   

    public void setSelectedBuildingToNull(){
        selectedBuilding = null;
    }

    /* *********************************************************************
                            GESTION DES HABITANTS
       ********************************************************************* */

    public void displayNumberResident(){
        Stage infoStage = new Stage();
        VBox root = new VBox(10); // Conteneur racine
        root.setStyle("-fx-padding: 20px; -fx-alignment: center; -fx-border-color: #cccccc; -fx-border-width: 2px;"
                + "-fx-background-color: #f9f9f9; -fx-border-radius: 5px; -fx-background-radius: 5px;");
        
        Scene scene = new Scene(root, 300, 300);
        infoStage.setScene(scene);
        infoStage.setTitle("Information sur le bâtiment");

    }

/* *********************************************************************
                            GESTION DES RESSOURCES
       ********************************************************************* */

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
    

/* *********************************************************************
                            EVENT_LISTENERS
       ********************************************************************* */    

    public void mapClick(EventHandler<MouseEvent> handler) {
        canvas.setOnMouseClicked(handler);
    }

    public void mapMouseMoved(EventHandler<MouseEvent> handler) {
        canvas.setOnMouseMoved(handler);
    }

    public void incrementResidents(EventHandler<ActionEvent> handler) {
        incrementResidentsButton.setOnAction(handler);
    }

    public void decrementResidents(EventHandler<ActionEvent> handler) {
        decrementResidentsButton.setOnAction(handler);
    }

    public void incrementWorkers(EventHandler<ActionEvent> handler) {
        incrementWorkersButton.setOnAction(handler);
    }

    public void decrementWorkers(EventHandler<ActionEvent> handler) {
        decrementWorkersButton.setOnAction(handler);
    }

    public void deleteBuilding(EventHandler<ActionEvent> handler) {
        deleteButton.setOnAction(handler);
    }


    
/* *********************************************************************
                                ALERTS
       ********************************************************************* */

    public void messageAlert(String alert, String message) {

        Platform.runLater(() -> {
            Stage alertStage = new Stage();
            alertStage.setTitle("Alert");
            Label alertLabel = new Label(alert);
            alertLabel.setStyle("-fx-text-fill: black; -fx-font-size: 14px; -fx-padding: 10px;");
            Label messageLabel = new Label(message);
            messageLabel.setStyle("-fx-text-fill: black; -fx-font-size: 14px; -fx-padding: 10px;");
            Button closeButton = new Button("Close");
            closeButton.setStyle("-fx-background-color: #d9534f; -fx-text-fill: white;");
            closeButton.setOnAction(event -> alertStage.close());
            VBox alertBox = new VBox(10, alertLabel, messageLabel, closeButton);
            alertBox.setStyle("-fx-padding: 20px; -fx-alignment: center; -fx-border-color: #cccccc; -fx-border-width: 2px;"
                    + "-fx-background-color: #f9f9f9; -fx-border-radius: 5px; -fx-background-radius: 5px;");
            Scene alertScene = new Scene(alertBox, 600, 150);
            alertStage.setScene(alertScene);
            alertStage.showAndWait();
        });
    }

/* *********************************************************************
                            OBSERVATEUR
       ********************************************************************* */
    @Override
    public void update(GameManager model) {
        Queue<Ticket> tickets = model.getTickets();
        while(!tickets.isEmpty()){
            Ticket ticket = tickets.poll();
            if(!ticket.validTicket()){
                
                
                System.out.println("Ticket invalid");
                continue;
            }
            System.out.println("Event: " + ticket.getEvent());
            Building building = (Building) ticket.getObject();
            switch(ticket.getEvent()){
                case CONSTRUIRE_BATIMENT:
                    drawTemporaryBuilding(building.getX(), building.getY(), building.getWidth(), building.getHeight());
                    break;
                case DETRUIRE_BATIMENT:

                    deleteBuildingImage(building.getX(), building.getY(), building.getWidth(), building.getHeight());
                    break;
                case AJOUTER_RESIDENT:
                System.out.println("Adding residentto building");
                    closeBuildingInformation();
                    initializeBuildingInfo(building.getName(), building.getNumberResident(), building.getNumberWorker());
                    showBuildingInformation();
                    break;
                case ENLEVER_RESIDENTS:
                    closeBuildingInformation();
                    initializeBuildingInfo(building.getName(), building.getNumberResident(), building.getNumberWorker());
                    showBuildingInformation();
                    break;
                case ASSIGNER_TRAVAILLEUR_A_BATIMENT:
                    closeBuildingInformation();
                    initializeBuildingInfo(building.getName(), building.getNumberResident(), building.getNumberWorker());
                    showBuildingInformation();
                    break;
                case ENLEVER_TRAVAILLEUR:
                    closeBuildingInformation();
                    initializeBuildingInfo(building.getName(), building.getNumberResident(), building.getNumberWorker());
                    showBuildingInformation();
                    break;
                case MISE_A_JOUR:
                    displayResources(model.getRessources());
                    break;
                case FIN_CONSTRUCTION:
                    deleteBuildingImage(building.getX(), building.getY(), building.getWidth(), building.getHeight());
                    drawBuilding(building.getX(), building.getY(), building.getWidth(), building.getHeight(), "/Sprites/Buildings/" + building.getName() + ".png");
                    break;
                default:
                    System.out.println("Event not found");
                    System.out.println("Event: " + ticket.getEvent());
                    break;
            }
        }
    }
}


