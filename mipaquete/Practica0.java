package mi paquete;
import java.util.Scanner;
public class Practica0 {
    static Scanner input = new Scanner (System.in);
    static void run () {
        String nombre;
        System.ou.print("Proporciona tu nombre: ");
        nombre = input.nextLine();
        System.out.printf("Bienvenida %s al curso de POO\n" ,nombre);
    }
    public static void main (String args[]) {
        run();
    }
}