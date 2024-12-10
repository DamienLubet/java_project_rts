package RTS.building;

import java.util.List;

import RTS.Map;
import RTS.Resource;

public class BuildingFactory {
    // build a building at the given coordinates on the map
    // if the required resources are available
    // and if it's possible to build the building at the given coordinates
    public static Building build(String buildingName, List<Resource> ressources, Map map, int x, int y) {
        Resource wood = null;
        Resource stone = null;

        //Find resources to build the building
        for (Resource ressource : ressources) {
            if (ressource.getName().equals("Wood")) {
                wood = ressource;
            }
            if (ressource.getName().equals("Stone")) {
                stone = ressource;
            }
        }
        int requiredWood = 0;
        int requiredStone = 0;
        Building building = null;

        try {
            switch (buildingName) {
                case "WoodenCabin":
                    requiredWood = 1;
                    building = new WoodenCabin();
                    break;

                case "SteelMill":
                    requiredWood = 100;
                    requiredStone = 50;
                    building = new SteelMill();
                    break;

                case "CementPlant":
                    requiredWood = 50;
                    requiredStone = 50;
                    building = new CementPlant();
                    break;

                case "ToolFactory":
                    requiredWood = 50;
                    requiredStone = 50;
                    building = new ToolFactory();
                    break;

                case "ApartmentBuilding":
                    requiredWood = 50;
                    requiredStone = 50;
                    building = new ApartmentBuilding();
                    break;

                case "Farm":
                    requiredWood = 5;
                    requiredStone = 5;
                    building = new Farm();
                    break;

                case "House":
                    requiredWood = 2;
                    requiredStone = 2;
                    building = new House();
                    break;

                case "Quarry":
                    requiredWood = 50;
                    building = new Quarry();
                    break;

                case "LumberMill":
                    requiredWood = 50;
                    requiredStone = 50;
                    building = new LumberMill();
                    break;

                default:
                    System.out.println("Building not found.");
                    return null;
            }

            map.addBuilding(building, x, y);
            // Vérifier les ressources disponibles
            if ((wood != null && wood.getQuantity() < requiredWood) ||
                (stone != null && stone.getQuantity() < requiredStone)) {
                System.out.println("Not enough resources to build " + buildingName);
                return null;
            }

            // Déduire les ressources après validation
            if (requiredWood > 0) {
                wood.removeAmount(requiredWood);
            }
            if (requiredStone > 0) {
                stone.removeAmount(requiredStone);
            }

            return building;

        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage());
            
        }
    }
}
