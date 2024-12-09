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
    private List<Building> buildings;
    private List<Resident> residents;
    private List<Resource> ressources;
    private List<Observer> observers;

    private Model(Map map){
        this.map = map;
        buildings = new ArrayList<>();
        residents = new ArrayList<>();
        ressources = setupRessource();
        observers = new ArrayList<>();
        
    }

    public static Model getInstance(Map map) {
        if (instance == null) {
            instance = new Model(map);
        }
        return instance;
    }

    public List<Resource> setupRessource(){
        List<Resource> ressources = new ArrayList<>();
        String[] ressourceNames = {"Food", "Wood", "Iron", "Stone","Coal", "Steel"};
        int[] ressourceQuantities = {200, 150, 500, 100, 500, 50};
        String[] ressourceIcons = {
            "/Sprites/food.png", "/Sprites/wood.png", "/Sprites/iron.png", "/Sprites/stone.png", "/Sprites/coal.png", "/Sprites/steel.png"
        };
    
        // Création des ressources avec les noms, quantités et icônes
        for (int i = 0; i < ressourceNames.length; i++) {
            ressources.add(new Resource(
                ressourceNames[i], 
                ressourceQuantities[i], 
                getClass().getResource(ressourceIcons[i]).toExternalForm()
            ));
        }

        return ressources;
    }

    // build a building at the given coordinates on the map
    public Building build(String buildingName, int x, int y) {
        try {
            // Crée un nouveau bâtiment et l'ajoute à la carte si possible
            Building building = BuildingFactory.build(buildingName, this.ressources, this.map, x, y);
            if (building != null) {
                buildings.add(building);
    
                // Ajouter les résidents requis
                while (building.getNumberResident() < building.getMinResident()) {
                    Resident resident = new Resident(null, building);
                    addResident(resident);
                }
    
                // Ajouter les travailleurs requis
                while (building.getNumberWorker() < building.getMinWorker()) {
                    boolean workerAssigned = false;
                    for (Resident resident : residents) {
                        if (!resident.isWorking()) {
                            resident.setWorkAt(building);
                            building.addWorker(1);
                            workerAssigned = true;
                            break;
                        }
                    }
                    if (!workerAssigned) {
                        Resident resident = new Resident(building, building);
                        addResident(resident);
                    }
                }
    
                return building; 
            }
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
        return null; // Retourne null si la création échoue
    }
    

    public Map getMap(){
        return map;
    }

    public List<Building> getBuildings(){
        return buildings;
    }

    public List<Resident> getResidents(){
        return residents;
    }

    public List<Resource> getRessources(){
        return ressources;
    }
    public void addBuilding(Building building, int x, int y){
        map.addBuilding(building, x, y);
        buildings.add(building);
    }

    public void addResident(Resident resident){
        resident.getHome().addResident(resident);
        if(resident.isWorking()){
            resident.getHome().addWorker(1);
        }
        residents.add(resident);        
    }
    
    @Override
    public void attach(Observer observer){
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer){
        observers.remove(observer);
    }

    @Override
    public void notifyObserver(){
        for(Observer observer : observers){
            observer.update(this);
        }
    }

    public void update(){
        for(Building building : buildings){
            if(building.isBuilt()){
                for(Resident resident : building.getResidents()){
                    try{
                        // resident consumes his food and produces resources at the building he works at
                        resident.FoodConsumption(ressources.get(0));
                        building.production(ressources);
                    } catch (IllegalArgumentException e){
                        System.out.println(e.getMessage());
                        System.out.println("erreur ici mon");
                        break;
                    }
                }
            }
            else{
                building.reduceTimeToBuild();
            }   
        }
        notifyObserver();
    }

    public void startBuildingConstruction(Building building, int x, int y, View view) {
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                Platform.runLater(() -> {
                    building.reduceTimeToBuild();
                    view.updateBuildingTimer(building, x, y, building.getTimeToBuild());

                    if (building.isBuilt()) {
                        timer.cancel();
                        view.drawBuilding(x, y, building.getWidth(), building.getHeight(),
                                "/Sprites/Buildings/" + building.getName() + ".png");
                        System.out.println(building.getName() + " construit à (" + x + ", " + y + ")");
                    }
                });
            }
        };
        timer.scheduleAtFixedRate(task, 0, 1000); // Exécute la tâche toutes les secondes
    }

}
