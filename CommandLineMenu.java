import java.util.Scanner;

public class CommandLineMenu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Boucle infinie pour afficher le menu
        while (true) {
            // Affichez le menu
            System.out.println("Menu :");
            System.out.println("A. Option 1");
            System.out.println("B. Option 2");
            System.out.println("C. Option 3");
            System.out.println("Q. Quitter");
            System.out.print("Votre choix : ");

            // Lire le choix de l'utilisateur
            char choice = scanner.next().toUpperCase().charAt(0);

            // Effectuer une action en fonction du choix de l'utilisateur
            switch (choice) {
                case 'A':
                    System.out.println("Vous avez choisi l'option 1.");
                    break;

                case 'B':
                    System.out.println("Vous avez choisi l'option 2.");
                    break;

                case 'C':
                    System.out.println("Vous avez choisi l'option 3.");
                    break;

                case 'Q':
                    System.out.println("Au revoir !");
                    scanner.close(); // Fermez le scanner avant de quitter
                    System.exit(0);

                default:
                    System.out.println("Choix invalide. Veuillez réessayer.");
            }

            // Ajoutez un saut de ligne pour la lisibilité
            System.out.println();
        }
    }
}
