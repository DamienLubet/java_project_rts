package RTS;

import RTS.Controller.Controller;
import RTS.Game.GameManager;
import RTS.View.View;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

public class RealTimeSystem extends Application {

    @Override
    public void start(Stage stage) {
        System.out.println("Démarrage de l'application...");
        View view = new View(stage);
        stage.setTitle("Real Time Strategy Game");
        GameManager gameManager = GameManager.getInstance(new Map(20, 20));

        Thread inputThread = new Thread(() -> {
            System.out.println("Lancement du thread de lecture des commandes...");
            Controller controller = new Controller(view, gameManager);
        });
        inputThread.setDaemon(true);
        inputThread.start();

        // Lancer un thread pour envoyer automatiquement la commande 'run'
        Thread autoRunThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(3000); // Attendre 3 secondes avant chaque actualisation
                    Platform.runLater(() -> gameManager.update()); // Mise à jour du modèle sur le thread FX
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        autoRunThread.setDaemon(true);
        autoRunThread.start();
    }
}
