package RTS.building;

import java.util.List;

import RTS.Resource;

public class SteelMill extends Building {
    public SteelMill(int x, int y) {
        super("SteelMill", x, y, 4, 3, 6, 0, 40);
    }
    
    @Override
    public boolean consumption(List<Resource> ressources) {
        //System.out.println("Steel Mill consumes 4 iron, 2 coal");
        Resource iron = null;
        Resource coal = null;
        for(Resource ressource : ressources){
            if(ressource.getName().equals("Iron")){
                iron = ressource;
            }
            if(ressource.getName().equals("Coal")){
                coal = ressource;
            }
        }
        if(iron == null || coal == null){
            System.out.println("Required resources not found.");
            return false;
        }
        if(iron.getQuantity() < 4 || coal.getQuantity() < 2){
            System.out.println("Not enough resources SteelMill.");
            return false;
        }
        iron.removeAmount(4);
        coal.removeAmount(2);
        return true;
    }

    @Override
    public void production(List<Resource> ressources) {
        if(!consumption(ressources)){
            return;
        }
        //System.out.println("Steel Mill produces 4 steel");
        for (Resource ressource : ressources) {
            if (ressource.getName().equals("Steel")) {
                ressource.addAmount(4);
            }
        }
    }
}
