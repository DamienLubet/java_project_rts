package RTS.building;

import java.util.List;

import RTS.Resource;

public class Farm extends Building {
    public Farm(){
        super("Farm", 3, 3, 2, 5, 3);
    }
    
    @Override
    public void production(List<Resource> ressources) {
        //System.out.println("Farm produces 10 food");
        for (Resource ressource : ressources) {
            if (ressource.getName().equals("Food")) {
                ressource.addAmount(10);
            }
        }
    }
}
