package ec.edu.espoch.proyectointegrador.modelos;

import ec.edu.espoch.proyectointegrador.enumeracion.tipoVariable;

// Formula: T(t) = T_amb + (T_ini - T_amb) * e^(-k * t)
public class modeloNewton extends formulaBase {

    private double temperaturaAmbiente;
    private double temperaturaInicial;
    private double constanteK;
    private double tiempo;

    public modeloNewton(double temperaturaAmbiente, double temperaturaInicial,
        double constanteK, double tiempo) {
        super(tipoVariable.TEMPERATURA);
        this.temperaturaAmbiente = temperaturaAmbiente;
        this.temperaturaInicial = temperaturaInicial;
        this.constanteK = constanteK;
        this.tiempo = tiempo;
    }

    @Override
    public double calcular() {
        return temperaturaAmbiente + (temperaturaInicial - temperaturaAmbiente) * Math.exp(-constanteK * tiempo);
    }
}
