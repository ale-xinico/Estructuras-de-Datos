import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class set{
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        Set<String> nombres = new HashSet<>();

        System.out.print("Ingresa 3 nombres: ");
        for (int i = 0; i < 3; i++) {
            nombres.add(entrada.nextLine()); 
        }

        System.out.println("Nombres únicos: " + nombres);
    }
}