package src;
import java.util.Scanner;

import src.building.Building;

public class RealTimeSystem {
    public static void main(String[] args) {
        //Manager manager = new Manager(map); // Supposons que vous avez une classe Manager
        Scanner scanner = new Scanner(System.in);
        // Initialise le jeu
        Map map = new Map(10,10); 
        GameManager gameManager = new GameManager(map);
        
        
        // Lire le choix de l’utilisateur et traiter la commande
        Thread inputThread = new Thread(()-> {
            while (true) {
                // Vérifie si une ligne est disponible avant de lire
                //if (scanner.hasNextLine()) {
                //String input = scanner.nextLine();
                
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
                        System.out.print("Entrez le nom du type de batîment : ");
                        String name = scanner.next();
                        gameManager.build(name, x, y);
                        break;
                    case 'D':
                        System.out.println("Affichage des bâtiments...");
                        gameManager.getBuildings().forEach(b -> {
                            System.out.println(b.getName());
                        });
                        break;
                    case 'E':
                        System.out.println("Ajout d’un habitant...");
                        System.out.print("Entrez le nom de l’habitant : ");
                        String residentName = scanner.next();
                        System.out.print("Le nouvel habitant est-il un travailleur ? (true/false) : ");
                        boolean worker = scanner.nextBoolean();
                        System.out.print("Entrez le nom du bâtiment où l’habitant va vivre : ");
                        String buildingName = scanner.next();
                        Building building = null;
                        for (Building b : gameManager.getBuildings()) {
                            if (b.getName().equals(buildingName)) {
                                building = b;
                                break;
                            }
                        }
                        gameManager.addResident(new Resident(residentName, worker, building));
                         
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
            });
        // Lancer le thread d’entr e
        inputThread.start();
        // Lancer un thread pour envoyer automatiquement la commande ’run’ en l’absence d’entr e
        Thread autoRunThread = new Thread(()-> {
            while (true) {
                try {
                    Thread.sleep(10000); // Attendre 5 secondes (ajustez selon vos besoins)
                    // Envoyer la commande qui fait évoluer le jeu
                    gameManager.update();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        // Lancer le thread ’autoRunThread’
        autoRunThread.start();
        // Attente des threads
        try {
            inputThread.join();
            autoRunThread.join();
        } catch (InterruptedException e) {
           e.printStackTrace();
        }
    }
}
