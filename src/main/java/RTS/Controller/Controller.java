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

    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;
        model.attach(view);

        Platform.runLater(() -> {
            displayMap();
            displayResources();
            displayBuildings();

            view.addCanvasClickListener(model);
        });
    }

    private void displayMap() {
        view.drawMap(model.getMap().getMapLayout());
    }

    private void displayResources() {
        view.displayResources(model.getRessources());
    }

    private void displayBuildings() {
        // Charger dynamiquement toutes les images des bâtiments
        List<String> buildingImages = getBuildingImagePaths("/Sprites/Buildings");
        view.displayBuildings(buildingImages);
    }

    private List<String> getBuildingImagePaths(String directoryPath) {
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
            System.err.println("Error loading building images: " + e.getMessage());
        }
        return imagePaths;
    }
}
