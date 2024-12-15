package RTS.Game.building;

import java.util.List;

import RTS.Game.Resource;

public class Quarry extends Building {
    public Quarry(int x, int y) {
        super("Quarry", x, y, 2, 2, 2, 2, 30);
    }

    @Override
    public void production(List<Resource> ressources) {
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
