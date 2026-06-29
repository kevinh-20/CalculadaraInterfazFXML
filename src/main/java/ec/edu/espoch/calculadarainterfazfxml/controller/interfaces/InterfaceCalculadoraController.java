package ec.edu.espoch.calculadarainterfazfxml.controller.interfaces;

import ec.edu.espoch.calculadarainterfazfxml.controller.model.ControllerModel;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class InterfaceCalculadoraController {

    private ControllerModel controllerModel;

    @FXML
    private TextField txtNumeroUno;

    @FXML
    private TextField txtNumeroDos;

    @FXML
    private Label lblResultado;

    @FXML
    private void initialize() {
        controllerModel = new ControllerModel(this);
    }

    @FXML
    private void sumarNumeros() {
        controllerModel.controlador("sumar");
    }

    @FXML
    private void restarNumeros() {
        controllerModel.controlador("restar");
    }

    @FXML
    private void multiplicarNumeros() {
        controllerModel.controlador("multiplicar");
    }

    @FXML
    private void dividirNumeros() {
        controllerModel.controlador("dividir");
    }

    public String getNumero1() {
        return txtNumeroUno.getText();
    }

    public String getNumero2() {
        return txtNumeroDos.getText();
    }

    public void mostrar(double resultado) {
        lblResultado.setText("Resultado: " + resultado);
    }

    public void mostrarerror() {
        lblResultado.setText("Error de datos");
    }

    public void mostrarMensaje(String mensaje) {
        lblResultado.setText(mensaje);
    }
}