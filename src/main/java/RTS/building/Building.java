package RTS.building;

import java.util.ArrayList;
import java.util.List;

import RTS.Resident;
import RTS.Resource;

public class Building {
    private final String name;
    private final int width;
    private final int height;
    private int timeToBuild;
    private int numberWorkers;
    private int numberResident;
    private int minWorker;
    private int minResident;
    private boolean isBuilt = false;
    private List<Resident> residents;

    public Building(String name, int width, int height, int timeToBuild, int minWorker, int minResident){
        this.name = name;
        this.width = width;
        this.height = height;
        this.timeToBuild = timeToBuild;
        this.minWorker = minWorker;
        this.minResident = minResident;
        this.numberWorkers = 0;
        this.numberResident = 0;
        residents = new ArrayList<>();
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

    public void addResident(Resident resident){
        this.numberResident += 1;
        residents.add(resident);
    }

    public void removeResident(Resident resident){
        if(this.numberResident > 0){
            this.numberResident -= 1;
            residents.remove(resident);
        }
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

    public int getNumberResident(){
        return numberResident;
    }

    public int getNumberWorker(){
        return numberWorkers;
    }

    public int getMinWorker(){
        return minWorker;
    }

    public int getMinResident(){
        return minResident;
    }

    public List<Resident> getResidents(){
        return residents;
    }

    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }

    public int getTimeToBuild(){
        return timeToBuild;
    }
}
