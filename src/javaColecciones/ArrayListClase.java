package javaColecciones;

import java.util.ArrayList;

public class ArrayListClase {
    public static void mostrarListaTareas() {
        ArrayList<String> listaTareas = new ArrayList<>();

        //Agregar tareas a la lista
        listaTareas.add("Recoger ropa lavandería");
        listaTareas.add("Pagar servicio luz");
        listaTareas.add("Hacer compra supermercado");
        listaTareas.add("Recoger sobrinos");
        listaTareas.add("Preparar cena");

        //Visualizar lista de tareas
        System.out.println("Mi lista de tareas: " + listaTareas);

        removerTarea(listaTareas);
        listarTareasPendientes(listaTareas);
    }

    public static void removerTarea(ArrayList<String> listaTareas) {
        //Remover tarea de la lista
        listaTareas.remove("Pagar servicio luz");
        System.out.println("Lista de tareas actualizada: " + listaTareas);
    }

    public static void listarTareasPendientes(ArrayList<String> listaTareas) {
        //Visualizar número de tareas pendientes
        System.out.println("Número de tareas pendientes: " + listaTareas.toArray().length);
    }
}
