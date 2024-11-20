package src.main.java.RTS.building;

import java.util.List;

import src.main.java.RTS.Resource;

public class ToolFactory extends Building {
    public ToolFactory(){
        super("ToolFactory", 4, 3, 8);
    }
    
    @Override
    public boolean consumption(List<Resource> ressources) {
        //System.out.println("Tool Factory consumes 4 steal, 4 coal");
        Resource steal = null;
        Resource coal = null;
        for(Resource ressource : ressources){
            if(ressource.getName().equals("Steal")){
                steal = ressource;
            }
            if(ressource.getName().equals("Coal")){
                coal = ressource;
            }
        }
        if(steal == null || coal == null){
            System.out.println("Required resources not found.");
            return false;
        }
        if(steal.getQuantity() < 4 || coal.getQuantity() < 4){
            System.out.println("Not enough resources.");
            return false;
        }
        steal.removeAmount(4);
        coal.removeAmount(4);
        return true;
    }

    @Override
    public void production(List<Resource> ressources) {
        if(!consumption(ressources)){
            return;
        }
        //System.out.println("Tool Factoru produces 10 tools");
        for (Resource ressource : ressources) {
            if (ressource.getName().equals("Tools")) {
                ressource.addAmount(10);
            }
        }
    }
}
