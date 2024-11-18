package src.building;

import src.Resident;
import src.Resource;

import java.util.List;


public class WoodenCabin extends Building {
    List<Resident> residents;
    public WoodenCabin(){
        super("Wooden Cabin", 1, 1, 2);
    }

    @Override
    public void production(List<Resource> ressources) {
        //System.out.println("Wooden Cabin produces 2 wood, 2 food");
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
