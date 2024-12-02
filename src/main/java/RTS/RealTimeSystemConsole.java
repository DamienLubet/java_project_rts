/*package RTS;
import java.util.List;
import java.util.Scanner;

import RTS.Model.Model;
import RTS.building.Building;

public class RealTimeSystemConsole {
    public static void main(String[] args) {
        //Manager manager = new Manager(map); // Supposons que vous avez une classe Manager
        Scanner scanner = new Scanner(System.in);
        // Initialise le jeu
        Map map = new Map(10,10); 
        Model gameManager = Model.getInstance(map);
        
        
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
                        System.out.print("Est-ce un travailleur ? (true/false) : ");
                        boolean isWorker = scanner.nextBoolean();

                        // Filtrer les bâtiments qui peuvent loger des habitants
                        List<Building> loggableBuildings = gameManager.getBuildings().stream()
                            .filter(b -> b.getName().equals("House") || b.getName().equals("ApartmentBuilding") ||
                                        b.getName().equals("WoodenCabin") || b.getName().equals("Farm") || 
                                        b.getName().equals("Quarry"))
                            .toList();

                        // Vérifier s'il y a des bâtiments disponibles pour loger les habitants
                        if (loggableBuildings.isEmpty()) {
                            System.out.println("Aucun bâtiment disponible pour loger un habitant. Ajoutez d'abord un bâtiment adapté.");
                            break;
                        }
                    
                        // Afficher la liste des bâtiments disponibles
                        System.out.println("Liste des bâtiments disponibles pour loger des habitants :");
                        for (int i = 0; i < loggableBuildings.size(); i++) {
                            Building b = loggableBuildings.get(i);
                            System.out.println(i + ": " + b.getName());
                        }
                    
                        // Demander à l'utilisateur de sélectionner un bâtiment
                        System.out.print("Entrez l'indice du bâtiment où l'habitant doit résider : ");
                        int buildingIndex = scanner.nextInt();
                    
                        // Vérifier si l'indice est valide
                        if (buildingIndex < 0 || buildingIndex >= loggableBuildings.size()) {
                            System.out.println("Indice invalide. Retour au menu principal.");
                            break;
                        }
                    
                        // Associer l'habitant au bâtiment sélectionné
                        Building home = loggableBuildings.get(buildingIndex);
                        //Resident newResident = new Resident(residentName, isWorker, home);
                        //gameManager.addResident(newResident);
                        if(isWorker && home != null){
                            home.addWorker(1);
                        }
                    
                        System.out.println("L'habitant " + residentName + " a été ajouté avec succès au bâtiment " + home.getName() + ".");
                        break;
                    
                    case 'F':
                        System.out.println("Affichage des habitants...");
                        gameManager.getResidents().forEach(resident -> {
                            System.out.println(resident.getName() + " (reside à : " + resident.getHome().getName() + " travaille : " + resident.isWorking() + ")");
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
 */