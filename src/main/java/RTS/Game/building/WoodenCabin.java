package RTS.Game.building;

import java.util.List;

import RTS.Game.Resource;


public class WoodenCabin extends Building {
    public WoodenCabin(int x, int y) {
        super("WoodenCabin", x, y, 1, 1, 2, 2, 2);
    }

    @Override
    public void production(List<Resource> ressources) {
        for (Resource ressource : ressources) {
            if (ressource.getName().equals("Wood")) {
                ressource.addAmount(2);
            }
            if (ressource.getName().equals("Food")) {
                ressource.addAmount(2);
            }
        }
    }
}
