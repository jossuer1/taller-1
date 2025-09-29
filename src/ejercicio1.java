import java.util.Scanner;
public class ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numeroEntero;
        double numeroDecimal;
        char letra= ' ';
        String nombre;
        boolean esVerdadero;


        System.out.println("Ingrese un número entero:");
        numeroEntero = sc.nextInt();

        System.out.println("Ingrese un número decimal:");
        numeroDecimal = sc.nextDouble();

        System.out.println("Ingrese un nombre:");
        nombre = sc.nextLine();

        System.out.println("Ingrese verdadero (true) o falso (false):");
        esVerdadero = sc.nextBoolean();


        System.out.println("El valor de la variable int es: " + numeroEntero);
        System.out.println("El valor de la variable double es: " + numeroDecimal);
        System.out.println("El valor de la variable char es: " + letra);
        System.out.println("El valor de la variable String es: " + nombre);
        System.out.println("El valor de la variable boolean es: " + esVerdadero);

        sc.close();

    }
}
