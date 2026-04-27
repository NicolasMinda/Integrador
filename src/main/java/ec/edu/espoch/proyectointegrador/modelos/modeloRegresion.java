package ec.edu.espoch.proyectointegrador.modelos;

import ec.edu.espoch.proyectointegrador.enumeracion.tipoVariable;

// regresion 
public class modeloRegresion extends formulaBase {

    private double[] x;
    private double[] y;
    private double xPrediccion;

    public modeloRegresion(tipoVariable variable, double[] x, double[] y,
        double xPrediccion) {
            super(variable);
            this.x = x;
            this.y = y;
        this.xPrediccion = xPrediccion;
    }

    @Override
    public double calcular() {
        int n = x.length;
        double sumX = 0, sumY = 0, sumXY = 0, sumX2 = 0;

        for (int i = 0; i < n; i++) {
            sumX  += x[i];
            sumY  += y[i];
            sumXY += x[i] * y[i];
            sumX2 += x[i] * x[i];
        }

        double b = (n * sumXY - sumX * sumY) / (n * sumX2 - sumX * sumX);
        double a = (sumY - b * sumX) / n;

        return a + b * xPrediccion;
    }
}
