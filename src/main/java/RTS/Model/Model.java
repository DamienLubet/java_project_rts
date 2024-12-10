package RTS.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import RTS.Map;
import RTS.Resident;
import RTS.Resource;
import RTS.View.Observer;
import RTS.View.View;
import RTS.building.Building;
import RTS.building.BuildingFactory;
import javafx.application.Platform;

public class Model implements Subject {

    private final Map map;
    private static Model instance;
    private final List<Building> buildings;
    private final List<Resident> residents;
    private final List<Resource> resources;
    private final List<Observer> observers;

    // Constructeur privé (Singleton)
    private Model(Map map) {
        this.map = map;
        this.buildings = new ArrayList<>();
        this.residents = new ArrayList<>();
        this.resources = initializeResources();
        this.observers = new ArrayList<>();
    }

    // Implémentation du Singleton
    public static Model getInstance(Map map) {
        if (instance == null) {
            instance = new Model(map);
        }
        return instance;
    }

    /* *********************************************************************
                               INITIALISATION
       ********************************************************************* */

    // Initialiser les ressources
    private List<Resource> initializeResources() {
        List<Resource> resources = new ArrayList<>();
        String[] names = {"Food", "Wood", "Iron", "Stone", "Coal", "Steel", "Cement", "Lumber", "Tools"};
        int[] quantities = {200, 150, 100, 200, 200, 50, 20, 20, 50};
        String[] icons = {
            "/Sprites/food.png", "/Sprites/wood.png", "/Sprites/iron.png",
            "/Sprites/stone.png", "/Sprites/coal.png", "/Sprites/steel.png", "/Sprites/cement.png", "/Sprites/lumber.png", "/Sprites/tools.png"
        };

        for (int i = 0; i < names.length; i++) {
            resources.add(new Resource(names[i], quantities[i], getClass().getResource(icons[i]).toExternalForm()));
        }

        return resources;
    }

    /* *********************************************************************
                                GESTION DES BÂTIMENTS
       ********************************************************************* */

    // Construire un bâtiment
    public Building build(String buildingName, int x, int y) {
        try {
            Building building = BuildingFactory.build(buildingName, resources, map, x, y);
            if (building != null) {
                buildings.add(building);
                addRequiredResidentsAndWorkers(building);
                return building;
            }
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
        return null;
    }

    // Ajouter les résidents et travailleurs nécessaires à un bâtiment
    private void addRequiredResidentsAndWorkers(Building building) {
        while (building.getNumberResident() < building.getMinResident()) {
            addResident(new Resident(null, building));
        }

        while (building.getNumberWorker() < building.getMinWorker()) {
            boolean workerAssigned = assignWorkerToBuilding(building);
            if (!workerAssigned) {
                addResident(new Resident(building, building));
            }
        }
    }

    // Assigner un résident comme travailleur à un bâtiment
    private boolean assignWorkerToBuilding(Building building) {
        for (Resident resident : residents) {
            if (!resident.isWorking()) {
                resident.setWorkAt(building);
                building.addWorker(1);
                return true;
            }
        }
        return false;
    }

    // Démarrer la construction d'un bâtiment
    public void startBuildingConstruction(Building building, int x, int y, View view) {
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                Platform.runLater(() -> handleBuildingConstruction(building, x, y, view, timer));
            }
        };

        view.drawTemporaryBuilding(x, y, building.getWidth(), building.getHeight());
        timer.scheduleAtFixedRate(task, 0, 1000);
    }

    // Gestion de la construction d'un bâtiment
    private void handleBuildingConstruction(Building building, int x, int y, View view, Timer timer) {
        building.reduceTimeToBuild();
        view.updateBuildingTimer(building, x, y, building.getTimeToBuild());

        if (building.isBuilt()) {
            timer.cancel();
            view.drawBuilding(x, y, building.getWidth(), building.getHeight(),
                    "/Sprites/Buildings/" + building.getName() + ".png");
            view.addBuildingButton(building);
            System.out.println(building.getName() + " construit à (" + x + ", " + y + ")");
        }
    }

    /* *********************************************************************
                                GESTION DES RESSOURCES
       ********************************************************************* */

    // Mise à jour des ressources et de la production
    public void updateResources() {
        for (Building building : buildings) {
            if (building.isBuilt()) {
                for (Resident resident : building.getResidents()) {
                    try {
                        resident.FoodConsumption(resources.get(0));
                        building.production(resources);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        break;
                    }
                }
            } else {
                building.reduceTimeToBuild();
            }
        }
        notifyObserver();
    }

    /* *********************************************************************
                                 OBSERVATEURS
       ********************************************************************* */

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObserver() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }

    /* *********************************************************************
                                  ACCESSEURS
       ********************************************************************* */

    public Map getMap() {
        return map;
    }

    public List<Building> getBuildings() {
        return buildings;
    }

    public List<Resident> getResidents() {
        return residents;
    }

    public List<Resource> getRessources() {
        return resources;
    }

    public void addBuilding(Building building, int x, int y) {
        map.addBuilding(building, x, y);
        buildings.add(building);
    }

    public void addResident(Resident resident) {
        resident.getHome().addResident(resident);
        if (resident.isWorking()) {
            resident.getHome().addWorker(1);
        }
        residents.add(resident);
    }
}
