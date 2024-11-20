package src.main.java.RTS;
import src.main.java.RTS.building.Building;

public class Resident {
    private final String name;
    private boolean worker;
    private Building home;

    public Resident(String name, boolean worker, Building home){
        this.name = name;
        this.worker = worker;
        this.home = home;
    }

    public String getName(){
        return name;
    }

    public boolean isWorking(){
        return worker;
    }

    public Building getHome(){
        return home;
    }

    
    public void moveIn(Building building){
        if(home != null){
            home.removeResident(1);
        }
        this.home = building;
        building.addResident(1);
    }

    public void FoodConsumption(Resource food){
        if(food.getQuantity() < 1){
            throw new IllegalArgumentException("Not enough food");
        }
        food.removeAmount(5);
    }
}
