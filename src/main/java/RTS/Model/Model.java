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
        String[] ressourceNames = {"Food", "Wood", "Stone", "Coal", "Iron", "Steel", "Cement", "Lumber", "Tools"};
        int[] ressourceQuantities = {100, 200, 0, 0, 0, 0, 0, 0, 0};
    
        for (int i = 0; i < ressourceNames.length; i++) {
            ressources.add(new Resource(ressourceNames[i], ressourceQuantities[i]));
        }
        return ressources;
    }

    // build a building at the given coordinates on the map
    public void build(String buildingName, int x, int y){
        try{
            Building building = BuildingFactory.build(buildingName, this.ressources);
            if(building != null){
                addBuilding(building, x, y);
            }
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        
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
        resident.getHome().addResident(1);
        if(resident.isWorking()){
            resident.getHome().addWorker(1);
        }
        residents.add(resident);        
    }


    public void update(){
        //System.out.println("Updating game state");
        for(Resident resident : residents){
            try{
                resident.FoodConsumption(ressources.get(0));
            } catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
        for(Building building : buildings){
            if(building.isBuilt()){
                //consume ressources to produce new ones
                building.production(ressources);
            }
            else{
                building.reduceTimeToBuild();
            }   
        }
    }
}
