package RTS.Controller;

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
        view.displayBuildings(List.of("/Sprites/Ground/SteelMill.png"));
    }
}
