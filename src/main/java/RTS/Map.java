package RTS;

import RTS.building.Building;

public class Map {
    private final int[][] tiles; // Matrice des tuiles (0 = libre, 1 = occupée)

    public Map(int width, int height) {
        this.tiles = new int[height][width];
    }

    // Vérifie si une tuile est libre
    public boolean isTileFree(int x, int y) {
        if (x < 0 || y < 0 || y >= tiles.length || x >= tiles[0].length) {
            return false; // Hors des limites de la carte
        }
        return tiles[y][x] == 0; // 0 indique une tuile libre
    }

    // Vérifie si un espace est libre pour placer un bâtiment
    public boolean canPlaceBuilding(Building building, int x, int y) {
        int width = building.getWidth();
        int height = building.getHeight();

        for (int i = y; i < y + height; i++) {
            for (int j = x; j < x + width; j++) {
                if (!isTileFree(j, i)) {
                    return false;
                }
            }
        }
        return true;
    }

    // Ajoute un bâtiment sur la carte en marquant ses tuiles comme occupées
    public void addBuilding(Building building, int x, int y) {
        int width = building.getWidth();
        int height = building.getHeight();

        for (int i = y; i < y + height; i++) {
            for (int j = x; j < x + width; j++) {
                tiles[i][j] = 1; // Marque les tuiles comme occupées
            }
        }
    }

    // Retourne la matrice des tuiles (pour affichage, etc.)
    public int[][] getMapLayout() {
        return tiles;
    }
}
