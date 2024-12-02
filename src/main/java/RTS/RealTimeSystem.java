package RTS;

import RTS.Controller.Controller;
import RTS.Model.Model;
import RTS.View.View;
import javafx.application.Application;
import javafx.stage.Stage;

public class RealTimeSystem extends Application {

    @Override
    public void start(Stage stage) {
        System.out.println("Démarrage de l'application...");
        View view = new View(stage);
        stage.setTitle("Real Time Strategy Game");
        Model gameManager = Model.getInstance(new Map(30, 30));
        Thread inputThread = new Thread(()-> {
            System.out.println("Lancement du thread de lecture des commandes...");
            Controller controller = new Controller(view, gameManager);
        });
        inputThread.setDaemon(true);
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
        autoRunThread.setDaemon(true);
        autoRunThread.start();
    }

}
