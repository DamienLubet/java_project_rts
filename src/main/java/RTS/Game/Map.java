package RTS.Game;

import RTS.Game.building.Building;

public class Map {

    private final int width;
    private final int height;
    private final Building[][] map;

    // Constructeur pour initialiser la carte
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.map = new Building[width][height];
    }

    /* *********************************************************************
                                ACCESSEURS
       ********************************************************************* */

    // Retourne les dimensions de la carte sous forme de tableau
    public int[] size() {
        return new int[]{width, height};
    }

    // Retourne la largeur de la carte
    public int getWidth() {
        return width;
    }

    // Retourne la hauteur de la carte
    public int getHeight() {
        return height;
    }
    
    public Building getBuildingAt(int x, int y) {
        return map[x][y];
    }

    /* *********************************************************************
                            GESTION DES BÂTIMENTS
       ********************************************************************* */

    // Ajouter un bâtiment à la carte
    public void addBuilding(Building building) {
        int x = building.getX();
        int y = building.getY();
        int buildingWidth = building.size()[0];
        int buildingHeight = building.size()[1];

        // Vérification des limites de la carte
        if (!isWithinBounds(x, y, buildingWidth, buildingHeight)) {
            throw new IllegalArgumentException("Le bâtiment dépasse les limites de la carte.");
        }

        // Vérification de chevauchement avec d'autres bâtiments
        if (isOverlapping(x, y, buildingWidth, buildingHeight)) {
            throw new IllegalArgumentException("Le bâtiment chevauche un autre bâtiment.");
        }

        // Ajout du bâtiment à la carte
        placeBuilding(building, x, y, buildingWidth, buildingHeight);
    }

    // Vérifie si un bâtiment est dans les limites de la carte
    private boolean isWithinBounds(int x, int y, int buildingWidth, int buildingHeight) {
        return x + buildingWidth <= width && y + buildingHeight <= height;
    }

    // Vérifie si un bâtiment chevauche un autre bâtiment
    private boolean isOverlapping(int x, int y, int buildingWidth, int buildingHeight) {
        for (int i = x; i < x + buildingWidth; i++) {
            for (int j = y; j < y + buildingHeight; j++) {
                if (map[i][j] != null) {
                    return true;
                }
            }
        }
        return false;
    }

    // Place un bâtiment sur la carte
    private void placeBuilding(Building building, int x, int y, int buildingWidth, int buildingHeight) {
        for (int i = x; i < x + buildingWidth; i++) {
            for (int j = y; j < y + buildingHeight; j++) {
                map[i][j] = building;
            }
        }
    }

    public void removeBuilding(Building building) {
        int x = building.getX();
        int y = building.getY();
        for (int i = x; i < x + building.getWidth(); i++) {
            for (int j = y; j < y + building.getHeight(); j++) {
                if (map[i][j] == building) {
                    map[i][j] = null;
                }
            }
        }
    }
    /* *********************************************************************
                              AFFICHAGE DE LA CARTE
       ********************************************************************* */

    // Afficher la carte dans la console
    public void printMap() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print(map[j][i] == null ? "•" : "X");
            }
            System.out.println();
        }
    }
}
