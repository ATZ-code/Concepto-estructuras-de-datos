package Arraylist;

import java.util.ArrayList;

import java.util.Scanner;

public class arraylist3 {
    public static void main(String[] args) {

        ArrayList<String> productos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        productos.add("Pan");
        productos.add("Leche");
        productos.add("Huevos");
        productos.add("Arroz");

        System.out.println("Lista actual: " + productos);

        System.out.print("Ingrese el producto a eliminar: ");
        String eliminar = sc.nextLine();

        if (productos.contains(eliminar)) {
            productos.remove(eliminar);
            System.out.println("Producto eliminado.");
        } else {
            System.out.println("El producto no existe.");
        }

        System.out.println("Lista final: " + productos);

        sc.close();
    }
}
