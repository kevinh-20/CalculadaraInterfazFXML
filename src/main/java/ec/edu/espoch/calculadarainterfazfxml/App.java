package ec.edu.espoch.calculadarainterfazfxml;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        
        System.out.println(App.class.getResource("/ec/edu/espoch/calculadarainterfazfxml/interface-calculadora.fxml"));

        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("/ec/edu/espoch/calculadarainterfazfxml/interface-calculadora.fxml")
        );

        Scene scene = new Scene(loader.load(), 500, 500);

        stage.setTitle("Calculadora");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
