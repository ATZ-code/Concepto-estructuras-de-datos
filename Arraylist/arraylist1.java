package Arraylist;
import java.util.ArrayList;

public class arraylist1 {
    public static void main(String[] args) {

        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Carlos");
        nombres.add("María");

        System.out.println("Elementos del ArrayList:");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
    }
}
