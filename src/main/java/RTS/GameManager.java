package src.main.java.RTS;
import java.util.List;

import src.main.java.RTS.building.ApartmentBuilding;
import src.main.java.RTS.building.Building;
import src.main.java.RTS.building.CementPlant;
import src.main.java.RTS.building.Farm;
import src.main.java.RTS.building.House;
import src.main.java.RTS.building.LumberMill;
import src.main.java.RTS.building.Quarry;
import src.main.java.RTS.building.SteelMill;
import src.main.java.RTS.building.ToolFactory;
import src.main.java.RTS.building.WoodenCabin;

import java.util.ArrayList;

public class GameManager {
    private final Map map;
    private List<Building> buildings;
    private List<Resident> residents;
    private List<Resource> ressources;

    public GameManager(Map map){
        this.map = map;
        buildings = new ArrayList<>();
        residents = new ArrayList<>();
        ressources = setupRessource();
        
    }

    public List<Resource> setupRessource(){
        List<Resource> ressources = new ArrayList<>();
        String[] ressourceNames = {"Food", "Wood", "Stone", "Coal", "Iron", "Steel", "Cement", "Lumber", "Tools"};
        int[] ressourceQuantities = {100, 200, 50, 0, 0, 0, 0, 0, 0};
    
        for (int i = 0; i < ressourceNames.length; i++) {
            ressources.add(new Resource(ressourceNames[i], ressourceQuantities[i]));
        }
    
        return ressources;
    }

    // build a building at the given coordinates on the map
    public void build(String buildingName, int x, int y){
        Building building = null;
        switch(buildingName){
            case "WoodenCabin":
                building = new WoodenCabin();
                break;
            case "SteelMill":
                building = new SteelMill();
                break;
            case "CementPlant":
                building = new CementPlant();
                break;
            case "ToolFactory":
                building = new ToolFactory();
                break;
            case "ApartmentBuilding":
                building = new ApartmentBuilding();
                break;
            case "Farm":
                building = new Farm();
                break;
            case "House":
                building = new House();
                break;
            case "Quarry":
                building = new Quarry();
                break;
            case "LumberMill":
                building = new LumberMill();
                break;
            default:
                System.out.println("Building not found");
        }
        if(building != null){
            try{
                addBuilding(building, x, y);
            }catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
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
