package src.main.java.RTS.building;

import java.util.List;

import src.main.java.RTS.Resource;

public class Quarry extends Building {
    public Quarry(){
        super("Quarry", 2, 2, 2);
    }

    @Override
    public void production(List<Resource> ressources) {
        //System.out.println("Quarry produces 4 stones, 4 iron, 4 coal");
        for (Resource ressource : ressources) {
            if(ressource.getName().equals("Stone")){
                ressource.addAmount(4);
            }
            if(ressource.getName().equals("Iron")){
                ressource.addAmount(4);
            }
            if(ressource.getName().equals("Coal")){
                ressource.addAmount(4);
            }
        }
    }
    
}
