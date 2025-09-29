import java.util.Scanner;
public class ejercicio3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.print("Ingrese un número decimal (double): ");
        double numeroDecimal = sc.nextDouble();

        int numeroEntero = (int) numeroDecimal;
        System.out.println("Número decimal ingresado: " + numeroDecimal);
        System.out.println("Número convertido a entero : " + numeroEntero);


        System.out.print("Ingrese un número entero (int): ");
        int otroEntero = sc.nextInt();

        double otroDecimal = otroEntero;
        System.out.println("Número entero ingresado: " + otroEntero);
        System.out.println("Número convertido a decimal : " + otroDecimal);

        sc.close();
    }
}
