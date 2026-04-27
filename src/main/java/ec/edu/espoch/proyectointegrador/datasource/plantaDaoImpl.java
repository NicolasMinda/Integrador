package ec.edu.espoch.proyectointegrador.datasource;

import ec.edu.espoch.proyectointegrador.daointerfaz.plantaDao;
import ec.edu.espoch.proyectointegrador.enumeracion.tipoVariable;
import ec.edu.espoch.proyectointegrador.objetos.datosPlanta;

public class plantaDaoImpl implements plantaDao {

    private datosPlanta registroTemperatura;
    private datosPlanta registroHumedadAmbiente;
    private datosPlanta registroHumedadSuelo;

    public plantaDaoImpl() {
        registroTemperatura     = new datosPlanta(tipoVariable.TEMPERATURA,
            "Temperatura foliar del rabano (C)");
        registroHumedadAmbiente = new datosPlanta(tipoVariable.HUMEDAD_AMBIENTE,
            "Humedad relativa del ambiente (%)");
        registroHumedadSuelo    = new datosPlanta(tipoVariable.HUMEDAD_SUELO,
            "Humedad volumetrica del suelo (%)");
    }

    @Override
    public void guardar(datosPlanta datos) {
        actualizar(datos.getTipo(), datos.getValorActual(), datos.getValorPredicho());
    }

    @Override
    public datosPlanta obtener(tipoVariable variable) {
        switch (variable) {
                case TEMPERATURA:      
                    return registroTemperatura;
                case HUMEDAD_AMBIENTE: 
                    return registroHumedadAmbiente;
                case HUMEDAD_SUELO:    
                    return registroHumedadSuelo;
            default:
        return null;
        }
    }
    @Override
    public void actualizar(tipoVariable variable, double valorActual, double valorPredicho) {
        datosPlanta reg = obtener(variable);
        if (reg != null) {
            reg.setValorActual(valorActual);
            reg.setValorPredicho(valorPredicho);
        }
    }
}
