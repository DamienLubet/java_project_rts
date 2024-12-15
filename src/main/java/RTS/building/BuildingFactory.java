package RTS.building;

import java.util.List;

import RTS.Map;
import RTS.Resource;

public class BuildingFactory {
    // build a building at the given coordinates on the map
    // if the required resources are available
    // and if it's possible to build the building at the given coordinates
    public static Building build(String buildingName, int x, int y) {
       switch (buildingName) {
        case "WoodenCabin":
            return new WoodenCabin(x, y);

        case "SteelMill":
            return new SteelMill(x, y);

        case "CementPlant":
            return new CementPlant(x, y);
        
        case "ToolFactory":
            return new ToolFactory(x, y);
            
        case "ApartmentBuilding":
            return new ApartmentBuilding(x, y);
            
        case "Farm":
            return new Farm(x, y);

        case "House":
            return new House(x, y);

        case "Quarry":
            return new Quarry(x, y);

        case "LumberMill":
            return new LumberMill(x, y);

        default:
            System.out.println("Building not found.");
            return null;
        }
    }

    public static boolean manageResources(Building building, List<Resource> resources) {
        Resource wood = null;
        Resource stone = null;

        //Find resources to build the building
        for (Resource ressource : resources) {
            if (ressource.getName().equals("Wood")) {
                wood = ressource;
            }
            if (ressource.getName().equals("Stone")) {
                stone = ressource;
            }
        }
        int requiredWood = 0;
        int requiredStone = 0;

        try {
            switch (building.getName()) {
                case "WoodenCabin":
                    requiredWood = 1;
                    break;

                case "SteelMill":
                    requiredWood = 100;
                    requiredStone = 50;
                    break;

                case "CementPlant":
                    requiredWood = 50;
                    requiredStone = 50;
                    break;

                case "ToolFactory":
                    requiredWood = 50;
                    requiredStone = 50;
                    break;

                case "ApartmentBuilding":
                    requiredWood = 50;
                    requiredStone = 50;
                    break;

                case "Farm":
                    requiredWood = 5;
                    requiredStone = 5;
                    break;

                case "House":
                    requiredWood = 2;
                    requiredStone = 2;
                    break;

                case "Quarry":
                    requiredWood = 50;
                    break;

                case "LumberMill":
                    requiredWood = 50;
                    requiredStone = 50;
                    break;

                default:
                    System.out.println("Building not found.");
                    return false;
            }

            // Vérifier les ressources disponibles
            if ((wood != null && wood.getQuantity() < requiredWood) ||
                (stone != null && stone.getQuantity() < requiredStone)) {
                throw new IllegalArgumentException("Ressources insuffisantes pour construire le bâtiment.");
            }

            // Déduire les ressources après validation
            if (requiredWood > 0) {
                wood.removeAmount(requiredWood);
            }
            if (requiredStone > 0) {
                stone.removeAmount(requiredStone);
            }

            return true;

        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }
}
