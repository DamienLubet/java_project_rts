package RTS;

import RTS.Controller.Controller;
import RTS.Model.Model;
import RTS.View.View;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        View view = new View(stage);
        Model model = Model.getInstance(new Map(10, 10));
        Controller controller = new Controller(view, model);
    }

}
