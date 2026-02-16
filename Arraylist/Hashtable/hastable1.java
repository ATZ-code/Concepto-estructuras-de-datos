package Arraylist.Hashtable;

import java.util.Hashtable;

public class hastable1 {
    public static void main(String[] args) {

        Hashtable<Integer, String> estudiantes = new Hashtable<>();

        estudiantes.put(1, "Ana");
        estudiantes.put(2, "Luis");
        estudiantes.put(3, "Carlos");

        System.out.println("Listado de estudiantes:");
        for (Integer clave : estudiantes.keySet()) {
            System.out.println("Clave: " + clave + " - Nombre: " + estudiantes.get(clave));
        }
    }
}
