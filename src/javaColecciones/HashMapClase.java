package javaColecciones;

import java.util.HashMap;
import java.util.Map;

public class HashMapClase {
    public static void agregarTrabajador() {
        Map<String, Double> nomina = new HashMap<>();

        //Adicionar trabajadores a la nómina
        System.out.println("\nNómina: ");
        nomina.put("Jorge", 2500.0);
        nomina.put("Santiago", 3000.0);
        nomina.put("Mónica", 5000.0);
        nomina.put("Victoria", 4500.0);

        listarNomina(nomina);
        actualizarSalario(nomina);
        calcularPromedioSalarios(nomina);
    }

    public static void listarNomina(Map<String, Double> nomina) {
        System.out.println("\nListar nómina: ");
        for(String empleado: nomina.keySet()) {
            System.out.println(empleado + ": $" + nomina.get(empleado));
        }
    }

    public static void actualizarSalario(Map<String, Double> nomina) {
        //Actualizar salario a Victoria
        System.out.println("\nActualización salario Victoria: ");
        nomina.put("Victoria", 6000.0);
        listarNomina(nomina);
    }

    public static void calcularPromedioSalarios(Map<String, Double> nomina) {
        System.out.println("\nCalcular promedio salarios nómina: ");
        double sumaNomina = 0;

        for(String empleado: nomina.keySet()) {
            System.out.println(empleado + ": $" + nomina.get(empleado));
            sumaNomina = sumaNomina + nomina.get(empleado);
        }

        double promedioNomina = sumaNomina / nomina.size();
        System.out.println("El promedio de los salarios es: " + promedioNomina);

    }
}
