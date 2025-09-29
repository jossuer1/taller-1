import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double numero1 ;
        double numero2;

        System.out.println("operaciones basicas:");
        System.out.println("Ingrese el primer numero:");
        numero1 = sc.nextDouble();
        System.out.println("ingrese el segundo numero:");
        numero2 = sc.nextDouble();
        double suma = numero1 + numero2;
        double resta = numero1 - numero2;
        double multiplicacion = numero1 * numero2;
        double division = numero1 /numero2;
        double modulo = numero2 != 0 ? numero1 % numero2 : 0;

        System.out.println("suma: " + suma);
        System.out.println("resta: " + resta);
        System.out.println("multiplicacion: " + multiplicacion);
        System.out.println("división: " + division);
        System.out.println("Módulo: " + modulo);


        sc.close();

    }

}
