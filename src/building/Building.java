package src.building;

import java.util.List;

import src.Resource;

public class Building {
    private final String name;
    private final int width;
    private final int height;
    private int timeToBuild;
    private int numberWorkers;
    private int numberResident;

    public Building(String name, int width, int height){
        this.name = name;
        this.width = width;
        this.height = height;
        
    }

    public boolean consumption(List<Resource> ressource){
        // Override this method in subclasses
        return false;
    }

    public void production(List<Resource> ressource){
        // Override this method in subclasses
    }

    //need time to build the building before it can be used
    public void isBuilding(){
        // Override this method in subclasses
    }

    public void addWorker(int number){
        this.numberWorkers += number;
    }

    public void removeWorker(int number){
        if(number > this.numberWorkers){
            this.numberWorkers = 0;
        }
        this.numberWorkers -= number;
    }

    public void addResident(int number){
        this.numberResident += number;
    }

    public void removeResident(int number){
        if(number > this.numberResident){
            this.numberResident = 0;
        }
        this.numberResident -= number;
    }

    public String getName(){
        return name;
    }

    public int[] size(){
        return new int[]{width, height};
    }

    

    

}
