package RTS.building;

import java.util.List;

import RTS.Resource;

public class CementPlant extends Building {
    public CementPlant(int x, int y) {
        super("CementPlant", x, y, 4, 3, 4, 0, 10);
    }

    @Override
    public boolean consumption(List<Resource> ressources) {
        //System.out.println("Cement Plant consumes 4 stones, 4 coal");
        Resource stone = null;
        Resource coal = null;

        for (Resource ressource : ressources) {
            if (ressource.getName().equals("Stone")) {
                stone = ressource;
            }
            if (ressource.getName().equals("Coal")) {
                coal = ressource;
            }
        }

        if (stone == null || coal == null) {
            System.out.println("Required resources not found.");
            return false;
        }

        if (stone.getQuantity() < 4 || coal.getQuantity() < 4) {
            System.out.println("Not enough resources.");
            return false;
        }

        stone.removeAmount(4);
        coal.removeAmount(4);
        return true;
    }

    @Override
    public void production(List<Resource> ressources) {
        
        if(!consumption(ressources)){
            return;
        }
        //System.out.println("Cement Plant produces 4 cement");
        for (Resource ressource : ressources) {
            if (ressource.getName().equals("Cement")) {
                ressource.addAmount(4);
            }
        }
    }

    @Override
    //need time to build the building before it can be used
    public void isBuilding() {

    }

}
