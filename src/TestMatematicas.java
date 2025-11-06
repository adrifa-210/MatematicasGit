import java.util.Scanner;
public class TestMatematicas {
    static void main(String[] args) {
        // Creamos el objeto escaner para poder pedir valores al usuario
        Scanner sc = new Scanner(System.in);

        // Pedimos al usuario que ingrese un numero
        System.out.println("Inserte un numero: ");
        int n = sc.nextInt();
        // Imprimimos la comprobacion
        System.out.println(n + " es divisible entre 2: " + Matematicas.esPar(n));

        // Pedimos al usuario que ingrese un numero
        System.out.println("Inserte un numero: ");
        n = sc.nextInt();
        // Imprimimos la comprobacion
        System.out.println(n + " es divisible entre 3: " + Matematicas.esDivisiblePorTres(n));

        // Pedimos al usuario que ingrese un numero
        System.out.println("Inserte un numero: ");
        n = sc.nextInt();
        // Imprimimos la comprobacion
        System.out.println(n + " es divisible entre 5: " + Matematicas.esDivisiblePorCinco(n));

    }
}
