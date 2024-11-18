import java.util.Scanner;

public class RealTimeSystem {

    public static void main(String[] args) {
        //Manager manager = new Manager(); // Supposons que vous avez une classe Manager
        Scanner scanner = new Scanner(System.in);

        // Thread pour lire les commandes de l'utilisateur
        Thread inputThread = new Thread(() -> {
            while (true) {
                // Vérifie si une ligne est disponible avant de lire
                if (scanner.hasNextLine()) {
                    String input = scanner.nextLine();
                    // Traiter la commande entrée par l'utilisateur
                    System.out.println("Commande reçue : " + input);
                    // Ajoutez ici le traitement de la commande
                }
            }
        });

        // Lancer le thread pour les entrées utilisateur
        inputThread.start();

        // Thread pour exécuter automatiquement une commande "run" toutes les 5 secondes
        Thread autoRunThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(5000); // Attendre 5 secondes
                    System.out.println("Commande automatique 'run' exécutée.");
                    // Ajoutez ici la logique pour faire évoluer le jeu automatiquement
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // Lancer le thread pour l'exécution automatique
        autoRunThread.start();

        // Attendre que les threads se terminent (ce qui ne se produira probablement jamais dans ce cas)
        try {
            inputThread.join();
            autoRunThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
