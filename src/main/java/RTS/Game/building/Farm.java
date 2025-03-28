package RTS.Game.building;

import java.util.List;

import RTS.Game.Resource;

public class Farm extends Building {
    public Farm(int x, int y) {
        super("Farm", x, y, 3, 3, 2, 5, 3);
    }
    
    @Override
    public void production(List<Resource> ressources) {
        for (Resource ressource : ressources) {
            if (ressource.getName().equals("Food")) {
                ressource.addAmount(10);
            }
        }
    }
}
