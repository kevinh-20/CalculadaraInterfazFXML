
package ec.edu.espoch.calculadarainterfazfxml.controller.model;

import ec.edu.espoch.calculadarainterfazfxml.controller.interfaces.InterfaceCalculadoraController;

import ec.edu.espoch.calculadoras.model.access.InterCalculadora;
import ec.edu.espoch.calculadoras.model.data.Calculadoras;
import ec.edu.espoch.calculadoras.model.objects.Calculadora;

public class ControllerModel {

    private Calculadora calculadora;
    private InterfaceCalculadoraController controllerInterface;
    InterCalculadora metodosCalcu = new Calculadoras();

    public ControllerModel(InterfaceCalculadoraController controllerInterface) {
        calculadora = new Calculadora();
        this.controllerInterface = controllerInterface;
    }

    public void controlador(String operacion) {
        try {
            double Numero1 = Double.parseDouble(controllerInterface.getNumero1().trim());
            double Numero2 = Double.parseDouble(controllerInterface.getNumero2().trim());

            calculadora.setNumero1(Numero1);
            calculadora.setNumero2(Numero2);

            double resultados = 0;

            switch (operacion) {
                case "sumar":
                    resultados = metodosCalcu.sumar(calculadora);
                    break;

                case "restar":
                    resultados = metodosCalcu.restar(calculadora);
                    break;

                case "multiplicar":
                    resultados = metodosCalcu.multiplicar(calculadora);
                    break;

                case "dividir":
                    resultados = metodosCalcu.dividir(calculadora);
                    break;

                default:
                    controllerInterface.mostrarerror();
                    return;
            }

            controllerInterface.mostrar(resultados);

        } catch (NumberFormatException e) {
            controllerInterface.mostrarerror();

        } catch (ArithmeticException e) {
            controllerInterface.mostrarMensaje(e.getMessage());
        }
    }
}

