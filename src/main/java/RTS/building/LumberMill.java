package src.main.java.RTS.building;

import java.util.List;

import src.main.java.RTS.Resource;

public class LumberMill extends Building {
    public LumberMill(){
        super("LumberMill", 3, 3, 4);
    }

    @Override
    public boolean consumption(List<Resource> ressources) {
        //System.out.println("Lumber Mill consumes 4 wood");
        Resource wood = null;

        for (Resource ressource : ressources) {
            if (ressource.getName().equals("Wood")) {
                wood = ressource;
            }
        }

        if (wood == null) {
            System.out.println("Required resources not found.");
            return false;
        }

        if (wood.getQuantity() < 4) {
            System.out.println("Not enough resources.");
            return false;
        }

        wood.removeAmount(4);
        return true;
    }

    @Override
    public void production(List<Resource> ressources) {
        if(!consumption(ressources)){
            return;
        }
        //System.out.println("Lumber Mill produces 4 lumber");
        for (Resource ressource : ressources) {
            if (ressource.getName().equals("Lumber")) {
                ressource.addAmount(4);
            }
        }
    }
}
