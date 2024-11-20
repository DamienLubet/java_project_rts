package src.main.java.RTS.building;

import java.util.List;

import src.main.java.RTS.Resource;

public class Building {
    private final String name;
    private final int width;
    private final int height;
    private int timeToBuild;
    private int numberWorkers;
    private int numberResident;
    private boolean isBuilt = false;

    public Building(String name, int width, int height, int timeToBuild){
        this.name = name;
        this.width = width;
        this.height = height;
        this.timeToBuild = timeToBuild;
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

    public boolean isBuilt(){
        return isBuilt;
    }

    public void reduceTimeToBuild(){
        if(timeToBuild > 0){
            timeToBuild--;
        }
        if(timeToBuild == 0){
            //System.out.println("is ready to use");
            isBuilt = true;
        }
    }

    

}
