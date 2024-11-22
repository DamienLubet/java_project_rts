package RTS;
import java.util.List;

import RTS.building.ApartmentBuilding;
import RTS.building.Building;
import RTS.building.BuildingFactory;
import RTS.building.CementPlant;
import RTS.building.Farm;
import RTS.building.House;
import RTS.building.LumberMill;
import RTS.building.Quarry;
import RTS.building.SteelMill;
import RTS.building.ToolFactory;
import RTS.building.WoodenCabin;

import java.util.ArrayList;

public class GameManager {
    private final Map map;
    private static GameManager instance;
    private List<Building> buildings;
    private List<Resident> residents;
    private List<Resource> ressources;

    private GameManager(Map map){
        this.map = map;
        buildings = new ArrayList<>();
        residents = new ArrayList<>();
        ressources = setupRessource();
        
    }

    public static GameManager getInstance(Map map) {
        if (instance == null) {
            instance = new GameManager(map);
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
