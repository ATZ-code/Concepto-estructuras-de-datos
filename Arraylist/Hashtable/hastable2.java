package Arraylist.Hashtable;
import java.util.Hashtable;
import java.util.Scanner;

public class hastable2 {
    public static void main(String[] args) {

        Hashtable<Integer, String> productos = new Hashtable<>();
        Scanner sc = new Scanner(System.in);

        productos.put(101, "Pan");
        productos.put(102, "Leche");
        productos.put(103, "Arroz");

        System.out.print("Ingrese la clave del producto a buscar: ");
        int clave = sc.nextInt();

        if (productos.containsKey(clave)) {
            System.out.println("Producto encontrado: " + productos.get(clave));
        } else {
            System.out.println("La clave no existe.");
        }

        sc.close();
    }
}
