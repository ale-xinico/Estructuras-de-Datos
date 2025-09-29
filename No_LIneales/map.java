import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class map {
    public static void main(String[] args){
         Scanner entrada = new Scanner(System.in);
        Map<String, Integer> edades = new HashMap<>();

        for (int i = 0; i < 2; i++) {
            System.out.println("Nombre: ");
            String nombre = entrada.nextLine();
            System.out.println("Edad: ");
            int edad = entrada.nextInt();
            entrada.nextLine(); 
            edades.put(nombre, edad);
        }

        System.out.println("Edades registradas: " + edades);
    }
}
