package RTS.Model;
import java.util.ArrayList;
import java.util.List;

import RTS.Map;
import RTS.Resident;
import RTS.Resource;
import RTS.building.Building;
import RTS.building.BuildingFactory;

public class Model {
    private final Map map;
    private static Model instance;
    private List<Building> buildings;
    private List<Resident> residents;
    private List<Resource> ressources;

    private Model(Map map){
        this.map = map;
        buildings = new ArrayList<>();
        residents = new ArrayList<>();
        ressources = setupRessource();
        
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
        int[] ressourceQuantities = {200, 100, 0, 100, 50, 0, 0, 0, 0};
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
    public void build(String buildingName, int x, int y){
        try{
            // create a new building and add it to the map if possible
            Building building = BuildingFactory.build(buildingName, this.ressources, this.map, x, y);
            if(building != null){
                buildings.add(building);
                while(building.getNumberResident() < building.getMinResident()){
                    Resident resident = new Resident(null, building);
                    addResident(resident);
                    //System.out.println("add one resident to building " + buildingName);
                }
                while(building.getNumberWorker() < building.getMinWorker()){
                    boolean workerAssigned = false;
                    for(Resident resident : residents){
                        if(!resident.isWorking()){
                            resident.setWorkAt(building);
                            building.addWorker(1);
                            System.out.println("add one worker to building " + buildingName);
                            workerAssigned = true;
                            break;
                        }
                    }
                    if(!workerAssigned){
                        System.out.println("add one resident that will work here" + buildingName);
                        Resident resident = new Resident(building, building);
                        addResident(resident);
                    }
                }
                System.out.println("Building " + buildingName + " at " + x + ", " + y + " with " + building.getNumberResident() + " residents");
            }
        }catch(IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());}
        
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
                        break;
                    }
                }
            }
            else{
                building.reduceTimeToBuild();
            }   
        }
    }

}
