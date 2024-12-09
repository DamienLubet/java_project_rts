package RTS;
import RTS.building.Building;

public class Map {
    private final int width;
    private final int height;
    private final Building[][] map;
    private final int[][] tiles; // Matrice des tuiles (0 = libre, 1 = occupée)

    public Map(int width, int height){
        this.width = width;
        this.height = height;
        map = new Building[width][height];
        tiles = new int[width][height];
    }

    public int[] size(){
        return new int[]{width, height};
    }

    public void addBuilding(Building building, int x, int y) {
        int buildingWidth = building.size()[0];
        int buildingHeight = building.size()[1];
    
        if (x + buildingWidth > width || y + buildingHeight > height) {
            throw new IllegalArgumentException("Building is out of bounds");
        }
        
        // Check if building is overlapping with another building
        for (int i = x; i < x + buildingWidth; i++) {
            for (int j = y; j < y + buildingHeight; j++) {
                if (map[i][j] != null) {
                    throw new IllegalArgumentException("Building is overlapping with another building");
                }
            }
        }
        // Add building to map
        for (int i = x; i < x + buildingWidth; i++) {
            for (int j = y; j < y + buildingHeight; j++) {
                map[i][j] = building;
            }
        }
    }

    public void printMap(){
        for(int i = 0; i < height; i++){
            for(int j = 0; j < width; j++){
                if(map[j][i] == null){
                    System.out.print("•");
                }else{
                    System.out.print("X");
                }
            }
            System.out.println();
        }
    }

// Retourne la matrice des tuiles (pour affichage, etc.)
    public int[][] getMapLayout() {
        return tiles;
    }
}
