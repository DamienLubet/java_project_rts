// package RTS;
// import java.util.List;
// import java.util.Scanner;

// import RTS.Model.Model;
// import RTS.building.Building;


// public class CommandLineMenu {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         Map map = new Map(10, 10);
//         Model gameManager = new Model(map);
//         while (true) {
//             // Affichez le menu
//             System.out.println("Menu:");
//             System.out.println("A: Afficher la map");
//             System.out.println("B: Afficher les ressources");
//             System.out.println("C. Ajouter un bâtiment");
//             System.out.println("D. Afficher les bâtiments");
//             System.out.println("E. Ajouter un habitant");
//             System.out.println("F. Afficher les habitants");
//             System.out.println("Q. Quitter");
//             System.out.print("Votre choix : ");
//             // Lisez le choix de l’utilisateur
//             char choice = scanner.next().toUpperCase().charAt(0);
//             // Effectuez une action en fonction du choix de l’utilisateur
//             switch (choice) {
//                 case 'A':
//                     System.out.println("Affichage de la map...");
//                     gameManager.getMap().printMap();
//                     break;
//                 case 'B':
//                     System.out.println("Affichage des ressources...");
//                     gameManager.getRessources().forEach(ressource -> {
//                         System.out.println(ressource.getName() + ": " + ressource.getQuantity());
//                     });
//                     break;
//                 case 'C':
//                     System.out.println("Ajout d’un bâtiment...");
//                     System.out.print("Entrez le nom du bâtiment : ");
//                     String buildingName = scanner.next();
//                     System.out.print("Entrez la position x : ");
//                     int x = scanner.nextInt();
//                     System.out.print("Entrez la position y : ");
//                     int y = scanner.nextInt();
//                     System.out.print("Entrez la hauteur du batîment : ");
//                     int height = scanner.nextInt();
//                     System.out.print("Entrez la largeur du batîment : ");
//                     int width = scanner.nextInt(); 
//                     Building building = new Building(buildingName, width, height,10);
//                     try{ 
//                         gameManager.addBuilding(building, x, y);
//                     }catch(IllegalArgumentException e){
//                         System.out.println(e.getMessage());
//                     }
//                     break;
//                 case 'D':
//                     System.out.println("Affichage des bâtiments...");
//                     gameManager.getBuildings().forEach(b -> {
//                         System.out.println(b.getName());
//                     });
//                     break;
//                 case 'E':
//                     System.out.println("Ajout d’un habitant...");
//                     System.out.print("Entrez le nom de l’habitant : ");
//                     String residentName = scanner.next();
//                     System.out.print("Est-ce un travailleur ? (true/false) : ");
//                     boolean isWorker = scanner.nextBoolean();
//                     // Filtrer les bâtiments qui peuvent loger des habitants
//                     List<Building> loggableBuildings = gameManager.getBuildings().stream()
//                         .filter(b -> b.getName().equals("House") || b.getName().equals("ApartmentBuilding") ||
//                                      b.getName().equals("WoodenCabin") || b.getName().equals("Farm") || 
//                                      b.getName().equals("Quarry"))
//                         .toList();
//                     // Vérifier s'il y a des bâtiments disponibles pour loger les habitants
//                     if (loggableBuildings.isEmpty()) {
//                         System.out.println("Aucun bâtiment disponible pour loger un habitant. Ajoutez d'abord un bâtiment adapté.");
//                         break;
//                         }

//                     // Afficher la liste des bâtiments disponibles
//                     System.out.println("Liste des bâtiments disponibles pour loger des habitants :");
//                     for (int i = 0; i < loggableBuildings.size(); i++) {
//                         Building b = loggableBuildings.get(i);
//                         System.out.println(i + ": " + b.getName());
//                     }
                
//                     // Demander à l'utilisateur de sélectionner un bâtiment
//                     System.out.print("Entrez l'indice du bâtiment où l'habitant doit résider : ");
//                     int buildingIndex = scanner.nextInt();
                
//                     // Vérifier si l'indice est valide
//                     if (buildingIndex < 0 || buildingIndex >= loggableBuildings.size()) {
//                         System.out.println("Indice invalide. Retour au menu principal.");
//                         break;
//                     }

//                     // Associer l'habitant au bâtiment sélectionné
//                     Building home = loggableBuildings.get(buildingIndex);
//                     Resident newResident = new Resident(residentName, isWorker, home);
//                     gameManager.addResident(newResident);

//                     System.out.println("L'habitant " + residentName + " a été ajouté avec succès au bâtiment " + home.getName() + ".");
//                     break;
//                 case 'F':
//                     System.out.println("Affichage des habitants...");
//                     gameManager.getResidents().forEach(r -> {
//                         System.out.println(r.getName() + " habite à " + r.getHome().getName());
//                     });
//                     break;
             
//                 case 'Q':
//                     System.out.println("Au revoir !");
//                     scanner.close(); // Fermez le scanner avant de quitter le programme
//                     System.exit(0);
//                 default:
//                     System.out.println("Choix invalide, veuillez réessayer.");
//             }    
//             // Ajoutez un saut de ligne pour la lisibilit
//             System.out.println();
//         }
//     }
// }