package RTS.Controller;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import RTS.Game.Event;
import RTS.Game.GameManager;
import RTS.View.View;
import RTS.building.Building;
import RTS.building.BuildingFactory;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Controller {

    private final View view;
    private final GameManager model;

    // Constructeur principal
    public Controller(View view, GameManager model) {
        this.view = view;
        this.model = model;
        this.model.attach(view);
        initializeView();
    }

    /* *********************************************************************
                             INITIALISATION
       ********************************************************************* */

    // Initialise le contrôleur et attache les éléments de la vue
    private void initializeView() {
        System.out.println("Affichage des bâtiments disponible...");
        List<String> buildingImages = loadBuildingImages("/Sprites/Buildings");
        Platform.runLater(() -> {
            view.displayBuildings(buildingImages);
            view.displayResources(model.getRessources());
            view.drawMap(model.getMap());
            //view.addCanvasClickListener(model);
        
        });
        
        clickOnMap();
        MouseMouvedOnMap();

    }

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

    /* *********************************************************************
                              Event Handlers
       ********************************************************************* */

    // Gère les événements de clic sur les boutons
    private void clickOnMap(){
        view.mapClick(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                
                int x = (int) (event.getX() / 40);
                int y = (int) (event.getY() / 40);
                String selectedBuilding = view.getSelectedBuilding();
                
                if(selectedBuilding == null){
                    System.out.println("Affichage des informations...");
                    try{
                        Building building = model.getBuildingAt(x, y);
                        showBuildingInfo(building);
                    }
                    catch(Exception e){
                        view.messageAlert("Erreur lors de l'affichage des informations :", e.getMessage());
                    }}
                else{
                    System.out.println("Construction d'un bâtiment...");
                    try{
                        String buildingName = selectedBuilding.substring(selectedBuilding.lastIndexOf("/") + 1, selectedBuilding.lastIndexOf("."));
                        model.build(buildingName, x, y );
                    }
                    catch(Exception e){
                        view.clearTransparentBuilding();
                        view.messageAlert("Erreur lors de la construction du bâtiment :", e.getMessage());
                        
                    }
                        view.setSelectedBuildingToNull();
                }
            }
            
        });
    }

    public void showBuildingInfo(Building building){
        if(building == null){
            view.messageAlert("Aucun bâtiment à cet emplacement", null);
            return;
        }
        if(!building.isBuilt()){
            view.messageAlert("Le bâtiment n'est pas encore construit", null);
            return;
        }

        view.initializeBuildingInfo(building.getName(), building.getNumberResident(), building.getNumberWorker());
        view.showBuildingInformation();
        residentAction(building);
    }

    // Gère les événements de déplacement de la souris sur la carte
    // ici on vérifie si le bâtiment peut être construit à l'emplacement de la souris
    // en l'affichant en transparence
    private void MouseMouvedOnMap(){
        view.mapMouseMoved(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                String selectedBuilding = view.getSelectedBuilding();
                if(selectedBuilding != null){
                    int x = (int) (event.getX() / 40);
                    int y = (int) (event.getY() / 40);
                    String buildingName = selectedBuilding.substring(selectedBuilding.lastIndexOf("/") + 1, selectedBuilding.lastIndexOf("."));
                    Building building = BuildingFactory.build(buildingName, x, y);

                    int width = building.getWidth();
                    int height = building.getHeight();
                    boolean canPlace = true;
                    for (int i = 0; i < width; i++) {
                        for (int j = 0; j < height; j++) {
                            int checkX = x + i;
                            int checkY = y + j;
                            try{
                                if (model.getBuildingAt(checkX, checkY) != null) {
                                    canPlace = false; 
                                    break;
                                }
                            }
                            catch(Exception e){
                                canPlace = false;
                                break;
                            }
                        }
                        if (!canPlace) {
                            break;
                        }
                    }
                    if (canPlace) {
                        view.drawTransparentBuilding(x, y, width, height, selectedBuilding);
                    }
                    else{
                        view.clearTransparentBuilding();
                    }
                }
            }
        });
    }

    public void residentAction(Building building){
        
        view.incrementResidents(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                try{
                    model.addResident(building);
                } catch(IllegalArgumentException e){
                    view.messageAlert("Erreur lors de la gestion des résidents", e.getMessage());
                }
            }
        });
        view.decrementResidents(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                try{
                    model.removeResident(building);
                } catch(IllegalArgumentException e){
                    view.messageAlert("Erreur lors de la gestion des résidents", e.getMessage());
                }
            }
        });
        view.incrementWorkers(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                try{
                    System.out.println("Ajout d'un travailleur");
                    model.addWorker(building);
                } catch(IllegalArgumentException e){
                    view.messageAlert("Erreur lors de la gestion des travailleurs", e.getMessage());
                }
            }
        });
        view.decrementWorkers(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                try{
                    model.removeWorker(building);
                } catch(IllegalArgumentException e){
                    view.messageAlert("Erreur lors de la gestion des travailleurs", e.getMessage());
                }
            }
        });
        view.deleteBuilding(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                    model.destructBuilding(building);
                    view.closeBuildingInformation();
            }
        });
        
    }
}
 