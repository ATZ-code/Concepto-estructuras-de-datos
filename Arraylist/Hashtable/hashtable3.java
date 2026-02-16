package Arraylist.Hashtable;
import java.util.Hashtable;
import java.util.Scanner;

public class hashtable3 {
    public static void main(String[] args) {

        Hashtable<Integer, String> agenda = new Hashtable<>();
        Scanner sc = new Scanner(System.in);

        agenda.put(1, "Juan");
        agenda.put(2, "María");
        agenda.put(3, "Pedro");

        System.out.println("Agenda actual: " + agenda);

        System.out.print("Ingrese la clave a eliminar: ");
        int claveEliminar = sc.nextInt();

        if (agenda.containsKey(claveEliminar)) {
            agenda.remove(claveEliminar);
            System.out.println("Contacto eliminado.");
        } else {
            System.out.println("La clave no existe.");
        }

        System.out.println("Agenda final: " + agenda);

        sc.close();
    }
}
