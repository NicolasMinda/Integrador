package ec.edu.espoch.proyectointegrador.objetos;

import ec.edu.espoch.proyectointegrador.enumeracion.tipoVariable;

public class datosPlanta {

    private tipoVariable tipoMedicion;
    private String descripcion;
    private double valorActual;
    private double valorPredicho;

    public datosPlanta(tipoVariable tipoMedicion, String descripcion) {
        this.tipoMedicion = tipoMedicion;
        this.descripcion = descripcion;
        this.valorActual = 0;
        this.valorPredicho = 0;
    }

    public void setValorActual(double v){
        valorActual   = v; 
    }
    public void setValorPredicho(double v){
        valorPredicho = v; 
    }
    public double getValorActual()   
    { 
        return valorActual;   
    }
    public double getValorPredicho()
    {
        return valorPredicho; 
    }
    public tipoVariable getTipo()                  
    { 
        return tipoMedicion;  
    }
    public String getDescripcion()
    {
        return descripcion;   
    }
}