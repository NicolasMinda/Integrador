package ec.edu.espoch.proyectointegrador.daointerfaz;

import ec.edu.espoch.proyectointegrador.enumeracion.tipoVariable;
import ec.edu.espoch.proyectointegrador.objetos.datosPlanta;

public interface plantaDao {
    void guardar(datosPlanta datos);
    datosPlanta obtener(tipoVariable variable);
    void actualizar(tipoVariable variable, double valorActual, double valorPredicho);
}
