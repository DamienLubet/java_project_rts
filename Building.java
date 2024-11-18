import java.util.ArrayList;
import java.util.List;


public class Building {
    // Attributs de base
    private final String name;                // Nom du bâtiment
    private final int width;                  // Largeur en cases sur la carte
    private final int height;                 // Hauteur en cases sur la carte
    private final int costWood;               // Coût en bois
    private final int costStone;              // Coût en pierre
    private final int constructionTime;       // Temps de construction (en jours)
    private final int maxInhabitants;         // Capacité maximale d'habitants
    private final int maxWorkers;             // Capacité maximale de travailleurs
    private final int consumptionPerDay;      // Consommation par jour
    private final int productionPerDay;       // Production par jour
    private int currentInhabitants;     // Nombre actuel d'habitants
    private int currentWorkers;         // Nombre actuel de travailleurs

    private List<String> inhabitants;
    // Constructeur

    public Building(String name, int width, int height, int costWood, int costStone, int constructionTime,
                    int maxInhabitants, int maxWorkers, int consumptionPerDay, int productionPerDay) {
        this.name = name;
        this.width = width;
        this.height = height;
        this.costWood = costWood;
        this.costStone = costStone;
        this.constructionTime = constructionTime;
        this.maxInhabitants = maxInhabitants;
        this.maxWorkers = maxWorkers;
        this.currentInhabitants = 0;  // Initialisé à 0 à la construction
        this.currentWorkers = 0;     // Initialisé à 0 à la construction
        this.consumptionPerDay = consumptionPerDay;
        this.productionPerDay = productionPerDay;
        this.inhabitants = new ArrayList<>();
    }

  

    // Getters
    public String getName() {
        return name;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getMaxInhabitants() {
        return maxInhabitants;
    }

    public int getMaxWorkers() {
        return maxWorkers;
    }

    public int getCurrentInhabitants() {
        return currentInhabitants;
    }

    public int getCurrentWorkers() {
        return currentWorkers;
    }

    // Méthode pour ajouter des habitants
    public boolean addInhabitants(int number) {
        if (currentInhabitants + number > maxInhabitants) {
            System.out.println("Erreur : Capacité maximale d'habitants atteinte pour " + name);
            return false;
        }
        currentInhabitants += number;
        return true;
    }

    // Méthode pour retirer des habitants
    public boolean removeInhabitants(int number) {
        if (currentInhabitants - number < 0) {
            System.out.println("Erreur : Impossible d'avoir un nombre négatif d'habitants.");
            return false;
        }
        currentInhabitants -= number;
        return true;
    }

    // Méthode pour ajouter des travailleurs
    public boolean addWorkers(int number) {
        if (currentWorkers + number > maxWorkers) {
            System.out.println("Erreur : Capacité maximale de travailleurs atteinte pour " + name);
            return false;
        }
        currentWorkers += number;
        return true;
    }

    // Méthode pour retirer des travailleurs
    public boolean removeWorkers(int number) {
        if (currentWorkers - number < 0) {
            System.out.println("Erreur : Impossible d'avoir un nombre négatif de travailleurs.");
            return false;
        }
        currentWorkers -= number;
        return true;
    }

    public int getProductionPerDay() {
        return productionPerDay;
    }

    @Override
    public String toString() {
        return "Building{" +
                "name='" + name + '\'' +
                ", dimensions=" + width + "x" + height +
                ", costWood=" + costWood +
                ", costStone=" + costStone +
                ", constructionTime=" + constructionTime +
                ", inhabitants=" + currentInhabitants + "/" + maxInhabitants +
                ", workers=" + currentWorkers + "/" + maxWorkers +
                ", consumptionPerDay=" + consumptionPerDay +
                ", productionPerDay=" + productionPerDay +
                '}';
    }


    
}
