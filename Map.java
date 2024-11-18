import java.util.ArrayList;
import java.util.List;

public class Map {
    // Dimensions de la carte
    private final int width; // Largeur de la carte (colonnes)
    private final int height; // Hauteur de la carte (lignes)

    // Grille 2D représentant l'espace de la carte
    private final Building[][] grid;

    // Liste des bâtiments placés sur la carte
    private final List<Building> buildings;

    // Constructeur
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new Building[height][width]; // Initialise la grille
        this.buildings = new ArrayList<>();
    }

    // Méthode pour vérifier si une position est valide et disponible
    private boolean isPositionValid(int startX, int startY, int buildingWidth, int buildingHeight) {
        // Vérifie les limites de la carte
        if (startX < 0 || startY < 0 || startX + buildingWidth > width || startY + buildingHeight > height) {
            return false;
        }

        // Vérifie si les cases nécessaires sont libres
        for (int y = startY; y < startY + buildingHeight; y++) {
            for (int x = startX; x < startX + buildingWidth; x++) {
                if (grid[y][x] != null) {
                    return false; // La case est déjà occupée
                }
            }
        }

        return true; // Toutes les cases sont libres
    }

    // Méthode pour ajouter un bâtiment à la carte
    public boolean addBuilding(Building building, int startX, int startY) {
        // Vérifie si la position est valide
        if (!isPositionValid(startX, startY, building.getWidth(), building.getHeight())) {
            System.out.println("Erreur : Impossible de placer le bâtiment " + building.getName() + " à cette position.");
            return false;
        }

        // Place le bâtiment sur la grille
        for (int y = startY; y < startY + building.getHeight(); y++) {
            for (int x = startX; x < startX + building.getWidth(); x++) {
                grid[y][x] = building;
            }
        }

        // Ajoute le bâtiment à la liste
        buildings.add(building);
        System.out.println("Bâtiment " + building.getName() + " ajouté avec succès.");
        return true;
    }

    // Méthode pour retirer un bâtiment de la carte
    public boolean removeBuilding(Building building) {
        if (!buildings.contains(building)) {
            System.out.println("Erreur : Le bâtiment " + building.getName() + " n'existe pas sur la carte.");
            return false;
        }

        // Supprime le bâtiment de la grille
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (grid[y][x] == building) {
                    grid[y][x] = null;
                }
            }
        }

        // Retire le bâtiment de la liste
        buildings.remove(building);
        System.out.println("Bâtiment " + building.getName() + " retiré avec succès.");
        return true;
    }

    // Méthode pour afficher l'état de la carte
    public void displayMap() {
        System.out.println("État de la carte :");
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (grid[y][x] == null) {
                    System.out.print(". "); // Case vide
                } else {
                    System.out.print("B "); // Case occupée par un bâtiment
                }
            }
            System.out.println();
        }
    }

    // Méthode pour récupérer la liste des bâtiments sur la carte
    public List<Building> getBuildings() {
        return buildings;
    }
}