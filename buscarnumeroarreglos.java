import java.util.Scanner;

public class buscarnumeroarreglos {
    public static void main(String[] args) {

        int[] numeros = {3, 7, 9, 12, 15, 20};
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número a buscar: ");
        int buscar = sc.nextInt();

        boolean encontrado = false;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscar) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            System.out.println("El número SI se encuentra en el arreglo.");
        } else {
            System.out.println("El número NO se encuentra en el arreglo.");
        }

        sc.close();
    }
}
