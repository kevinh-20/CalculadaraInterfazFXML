module ec.edu.espoch.calculadarainterfazfxml {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    
    opens ec.edu.espoch.calculadarainterfazfxml.controller.interfaces to javafx.fxml;
    exports ec.edu.espoch.calculadarainterfazfxml;
    exports ec.edu.espoch.calculadarainterfazfxml.controller.interfaces;
}
