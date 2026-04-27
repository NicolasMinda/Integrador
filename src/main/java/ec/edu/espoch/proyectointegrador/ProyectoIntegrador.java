package ec.edu.espoch.proyectointegrador;

import ec.edu.espoch.proyectointegrador.datasource.plantaDaoImpl;
import ec.edu.espoch.proyectointegrador.enumeracion.tipoVariable;
import ec.edu.espoch.proyectointegrador.modelos.modeloNewton;
import ec.edu.espoch.proyectointegrador.modelos.modeloRegresion;
import ec.edu.espoch.proyectointegrador.objetos.datosPlanta;
import java.util.Scanner;

public class ProyectoIntegrador {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        plantaDaoImpl daoPlanta = new plantaDaoImpl();
        int opcion = 0;

        do {
            System.out.println("\n-------------------------------------------------");
            System.out.println("   SISTEMA DE PREDICCION AGRICOLA - RABANO");
            System.out.println("-------------------------------------------------");
            System.out.println("  1. Predecir Temperatura");
            System.out.println("  2. Predecir Humedad Ambiente");
            System.out.println("  3. Predecir Humedad del Suelo");
            System.out.println("  4. Ver Resultados");
            System.out.println("  5. Salir");
            System.out.println("-------------------------------------------------");
            System.out.print("  Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                // OPCION 1: TEMPERATURA — Modelo de Newton
                case 1:
                    System.out.println("\n--- PREDICCION DE TEMPERATURA ---");
                    System.out.println("(Modelo: Enfriamiento de Newton)");
                    System.out.println("---------------------------------");

                    System.out.print("Temperatura ambiente (C): ");
                    double tempAmbiente = sc.nextDouble();

                    System.out.print("Temperatura Humedad pasada(C): ");
                    double tempInicial = sc.nextDouble();

                    System.out.print("Que tan rapido se queda la planta sin las condiciones ideales? (k): ");
                    double constanteK = sc.nextDouble();

                    System.out.print("Tiempo transcurrido de la humedad pasada con la actual (horas): ");
                    double tiempo = sc.nextDouble();

                    System.out.print("Temperatura Humedad antual (C): ");
                    double tempActual = sc.nextDouble();

                    modeloNewton newton = new modeloNewton(tempAmbiente, tempInicial, constanteK, tiempo);
                    daoPlanta.actualizar(tipoVariable.TEMPERATURA, tempActual, newton.calcular());

                    System.out.println("\n>>> Temperatura predicha: " + String.format("%.2f", newton.calcular()) + " C");
                    System.out.println(" Datos guardados correctamente.");
                    break;

                // OPCION 2: HUMEDAD AMBIENTE — Regresion Lineal
                    
                case 2:
                    System.out.println("\n--- PREDICCION DE HUMEDAD AMBIENTE ---");
                    System.out.println("(Modelo: Regresion Lineal)");
                    System.out.println("--------------------------------------");

                    System.out.print("Cuantos datos historicos tiene: ");
                    int nAmb = sc.nextInt();

                    double[] horasDia   = new double[nAmb];
                    double[] humedadAmb = new double[nAmb];

                    for (int i = 0; i < nAmb; i++) {
                        System.out.print("  Hora del dia [" +(i+1)+ "]: ");
                        horasDia[i] = sc.nextDouble();
                        System.out.print("  Humedad ambiente [" +(i+1)+ "] % : ");
                        humedadAmb[i] = sc.nextDouble();
                    }

                    System.out.print("A que hora quiere predecir: ");
                    double horaPrediccion = sc.nextDouble();

                    System.out.print("Humedad ambiente medida ahora (%): ");
                    double humAmbActual = sc.nextDouble();

                    modeloRegresion regAmb = new modeloRegresion(
                        tipoVariable.HUMEDAD_AMBIENTE, horasDia, humedadAmb, horaPrediccion
                    );
                    daoPlanta.actualizar(tipoVariable.HUMEDAD_AMBIENTE, humAmbActual, regAmb.calcular());
                    System.out.println("\n>>> Humedad ambiente predicha: " + String.format("%.2f", regAmb.calcular()) + " %");
                    System.out.println(">>> Datos guardados correctamente.");
                    break;

                // OPCION 3: HUMEDAD DEL SUELO — Regresion Lineal
           
                case 3:
                    System.out.println("\n--- PREDICCION DE HUMEDAD DEL SUELO ---");
                    System.out.println("(Modelo: Regresion Lineal)");
                    System.out.println("---------------------------------------");

                    System.out.print("Cuantos datos historicos tiene     : ");
                    int nSuelo = sc.nextInt();

                    double[] diasRiego    = new double[nSuelo];
                    double[] humedadSuelo = new double[nSuelo];

                    for (int i = 0; i < nSuelo; i++) {
                        System.out.print("  Dias tras riego [" +(i+1)+ "]     : ");
                        diasRiego[i] = sc.nextDouble();
                        System.out.print("  Humedad suelo [" +(i+1)+ "]    %  : ");
                        humedadSuelo[i] = sc.nextDouble();
                    }

                    System.out.print("Que dia quiere predecir            : ");
                    double diaPrediccion = sc.nextDouble();
                    System.out.print("Humedad del suelo medida ahora (%) : ");
                    double humSueloActual = sc.nextDouble();
                    modeloRegresion regSuelo = new modeloRegresion(
                        tipoVariable.HUMEDAD_SUELO, diasRiego, humedadSuelo, diaPrediccion
                    );
                    daoPlanta.actualizar(tipoVariable.HUMEDAD_SUELO, humSueloActual, regSuelo.calcular());
                    System.out.println("\n>>> Humedad del suelo predicha: " + String.format("%.2f", regSuelo.calcular()) + " %");
                    System.out.println(">>> Datos guardados correctamente.");
                    break;

                // OPCION 4: VER RESULTADOS
              
                case 4:
                    datosPlanta resTemp = daoPlanta.obtener(tipoVariable.TEMPERATURA);
                    datosPlanta resHumAmb = daoPlanta.obtener(tipoVariable.HUMEDAD_AMBIENTE);
                    datosPlanta resHumSuelo = daoPlanta.obtener(tipoVariable.HUMEDAD_SUELO);

                    System.out.println("\n-------------------------------------------------");
                    System.out.println("          RESULTADOS DE PREDICCION");
                    System.out.println("-------------------------------------------------");

                    System.out.println("\n" + resTemp.getDescripcion());
                    System.out.println("  Modelo: Enfriamiento de Newton");
                    System.out.printf ("  Medido: %.2f C%n",resTemp.getValorActual());
                    System.out.printf ("  Predicho : %.2f C%n",resTemp.getValorPredicho());

                    System.out.println("\n" + resHumAmb.getDescripcion());
                    System.out.println("  Modelo: Regresion Lineal");
                    System.out.printf ("  Medido: %.2f %n",resHumAmb.getValorActual());
                    System.out.printf ("  Predicho: %.2f %n",resHumAmb.getValorPredicho());

                    System.out.println("\n" + resHumSuelo.getDescripcion());
                    System.out.println("  Modelo:Regresion Lineal");
                    System.out.printf ("  Medido:%.2f %n",resHumSuelo.getValorActual());
                    System.out.printf ("  Predicho:%.2f %n",resHumSuelo.getValorPredicho());
                    
                    System.out.println("\n-------------------------------------------------");
                    break;
                // OPCION 5: SALIR
                case 5:
                    System.out.println("\n  Hasta luego. Cerrando el sistema\n");
                    break;

                default:
                    System.out.println("\n  Opcion no valida. Intente de nuevo");
            }

        } while (opcion != 5);
        sc.close();
    }
}
