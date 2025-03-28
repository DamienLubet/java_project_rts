package RTS.Game.building;

import java.util.ArrayList;
import java.util.List;

import RTS.Game.Resident;
import RTS.Game.Resource;

public class Building {
    private final String name;
    private final int x; // Position x du bâtiment
    private final int y; // Position y du bâtiment
    private final int width;
    private final int height;
    private int timeToBuild;
    private int initialTimeToBuild;
    private int numberWorkers;
    private int numberResident;
    private int minWorker;
    private int minResident;
    private int maxWorker;
    private int maxResident;
    private boolean isBuilt = false;
    private List<Resident> residents;
    private List<Resident> workers;

    public Building(String name, int x, int y, int width, int height, int timeToBuild, int Resident, int Worker){
        this.name = name;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.initialTimeToBuild = timeToBuild;
        this.timeToBuild = timeToBuild;
        this.minWorker = Worker / 2;
        if(name.equals("Quarry")){
            this.minWorker = 6;
        }
        this.minResident = Resident / 2;
        this.maxWorker = Worker;
        this.maxResident = Resident;
        this.numberWorkers = 0;
        this.numberResident = 0;
        residents = new ArrayList<>();
        workers = new ArrayList<>();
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

    public void addWorker(Resident worker){
        if(this.numberWorkers < this.maxWorker){
            this.numberWorkers += 1;
            workers.add(worker);
            worker.setWorkAt(this);
        }
    }
    
    public void removeWorker(Resident worker){
        if(this.numberWorkers > this.minWorker){
            this.numberWorkers -= 1;
            workers.remove(worker);
            worker.setStopWorking();
        }
    }
    

    public void addResident(Resident resident){
        if(this.numberResident < this.maxResident){
            this.numberResident += 1;
            residents.add(resident);
        }
        
    }

    public void removeResident(Resident resident){
        if(this.numberResident > this.minResident){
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

    public int getMaxWorker(){
        return maxWorker;
    }

    public int getMaxResident(){
        return maxResident;
    }

    public List<Resident> getResidents(){
        return residents;
    }

    public List<Resident> getWorkers(){
        return workers;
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

    public int getInitialTimeToBuild(){
        return initialTimeToBuild;
    }

    public int getX(){
        return x;
    }
    
    public int getY(){
        return y;
    }
}
