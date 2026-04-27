package ec.edu.espoch.proyectointegrador.modelos;

import ec.edu.espoch.proyectointegrador.enumeracion.tipoVariable;

public abstract class formulaBase {

    protected tipoVariable variable;

    public formulaBase(tipoVariable variable) 
    {
        this.variable = variable;
    }

    public abstract double calcular();

    public tipoVariable getVariable() {
        return variable;
    }
}
