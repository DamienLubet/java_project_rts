package src;
import java.util.Scanner;
import src.building.Building;


public class CommandLineMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map map = new Map(10, 10);
        GameManager gameManager = new GameManager(map);
        while (true) {
            // Affichez le menu
            System.out.println("Menu:");
            System.out.println("A: Afficher la map");
            System.out.println("B: Afficher les ressources");
            System.out.println("C. Ajouter un bâtiment");
            System.out.println("D. Afficher les bâtiments");
            System.out.println("E. Ajouter un habitant");
            System.out.println("F. Afficher les habitants");
            System.out.println("Q. Quitter");
            System.out.print("Votre choix : ");
            // Lisez le choix de l’utilisateur
            char choice = scanner.next().toUpperCase().charAt(0);
            // Effectuez une action en fonction du choix de l’utilisateur
            switch (choice) {
                case 'A':
                    System.out.println("Affichage de la map...");
                    gameManager.getMap().printMap();
                    break;
                case 'B':
                    System.out.println("Affichage des ressources...");
                    gameManager.getRessources().forEach(ressource -> {
                        System.out.println(ressource.getName() + ": " + ressource.getQuantity());
                    });
                    break;
                case 'C':
                    System.out.println("Ajout d’un bâtiment...");
                    System.out.print("Entrez la position x : ");
                    int x = scanner.nextInt();
                    System.out.print("Entrez la position y : ");
                    int y = scanner.nextInt();
                    System.out.print("Entrez la hauteur du batîment : ");
                    int height = scanner.nextInt();
                    System.out.print("Entrez la largeur du batîment : ");
                    int width = scanner.nextInt(); 
                    Building building = new Building("Maison", width, height);
                    try{ 
                        gameManager.addBuilding(building, x, y);
                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 'D':
                    System.out.println("Affichage des bâtiments...");
                    gameManager.getBuildings().forEach(b -> {
                        System.out.println(b.getName());
                    });
                    break;
                case 'Q':
                    System.out.println("Au revoir !");
                    scanner.close(); // Fermez le scanner avant de quitter le programme
                    System.exit(0);
                default:
                    System.out.println("Choix invalide, veuillez réessayer.");
            }    
            // Ajoutez un saut de ligne pour la lisibilit
            System.out.println();
        }
    }
}