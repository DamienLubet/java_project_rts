package RTS;

import RTS.Controller.Controller;
import RTS.Game.GameManager;
import RTS.Game.Map;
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
        
        Thread autoRunThread = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) { 
                try {
                    Thread.sleep(3000); 
                    Platform.runLater(() -> {
                        gameManager.update();
                    });
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break; // Sort de la boucle
                }
            }
        });
        autoRunThread.setDaemon(true);
        autoRunThread.start();
    
        // Fermer l'application proprement
        stage.setOnCloseRequest(event -> {
            System.out.println("Fermeture de l'application...");
            autoRunThread.interrupt();
            Platform.exit();
            System.exit(0); 
        });
    }


}
