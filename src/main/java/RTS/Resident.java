package RTS;
import RTS.building.Building;

public class Resident {
    private final String name;
    private boolean worker;
    private Building home;
    private Building work;

    public Resident(String name, Building work, Building home){
        this.name = name;
        this.work = work;
        if(this.work == null){
            this.worker = false;
        } else {
            this.worker = true;
        }
        this.home = home;
    }

    public Resident(Building work, Building home){
        this.name = "Resident";
        this.work = work;
        if(this.work == null){
            this.worker = false;
        } else {
            this.worker = true;
        }
        this.home = home;
        //this.eat = true;
    }

    public String getName(){
        return name;
    }

    public boolean isWorking(){
        return worker;
    }

    public Building getWork(){
        return work;
    }
    public Building getHome(){
        return home;
    }

    
    public void moveIn(Building building){
        if(home != null){
            home.removeResident(this);
        }
        this.home = building;
        building.addResident(this);
    }

    public void FoodConsumption(Resource food){
        if(food.getQuantity() < 1){
            //throw new IllegalArgumentException("Not enough food");
            return;
        }
        food.removeAmount(1);
        
    }

    public void setWorkAt(Building work){
        this.work = work;
        this.worker = true;
    }

    public void setStopWorking(){
        this.work = null;
        this.worker = false;
    }

}
