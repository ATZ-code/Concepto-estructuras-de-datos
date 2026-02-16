package Arraylist;

import java.util.ArrayList;

public class arraylist2 {
    public static void main(String[] args) {

        ArrayList<Integer> numeros = new ArrayList<>();
        int suma = 0;

        numeros.add(5);
        numeros.add(10);
        numeros.add(15);
        numeros.add(20);

        for (int num : numeros) {
            suma += num;
        }

        System.out.println("La suma de los números es: " + suma);
    }
}
