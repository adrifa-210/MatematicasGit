import java.util.Scanner;
public class TestMatematicas {
    static void main(String[] args) {
        // Creamos el objeto escaner para poder pedir valores al usuario
        Scanner sc = new Scanner(System.in);

        // Pedimos al usuario que ingrese un numero
        System.out.println("Inserte un numero: ");
        int n = sc.nextInt();

        // Imprimimos la comprobacion
        System.out.println(Matematicas.esPar(n));

    }
}
