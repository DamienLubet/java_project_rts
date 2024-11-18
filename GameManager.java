import java.util.ArrayList;
import java.util.List;

public class GameManager {
    // Liste des bâtiments
    private final List<Building> buildings;

    // Liste des habitants
    private final List<Inhabitant> inhabitants;

    // Constructeur
    public GameManager() {
        this.buildings = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    // Méthodes pour gérer les bâtiments
    public void addBuilding(Building building) {
        buildings.add(building);
        System.out.println("Bâtiment " + building.getName() + " ajouté.");
    }

    public void removeBuilding(Building building) {
        if (buildings.remove(building)) {
            System.out.println("Bâtiment " + building.getName() + " retiré.");
        } else {
            System.out.println("Bâtiment " + building.getName() + " non trouvé.");
        }
    }

    public List<Building> getBuildings() {
        return buildings;
    }

    // Méthodes pour gérer les habitants
    public void addInhabitant(Inhabitant inhabitant) {
        inhabitants.add(inhabitant);
        System.out.println("Habitant " + inhabitant.getName() + " ajouté.");
    }

    public void removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            System.out.println("Habitant " + inhabitant.getName() + " retiré.");
        } else {
            System.out.println("Habitant " + inhabitant.getName() + " non trouvé.");
        }
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }
}
