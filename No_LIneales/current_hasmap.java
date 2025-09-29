import java.util.Scanner;
import java.util.concurrent.ConcurrentHashMap;

public class current_hasmap {
public static void main(String[] args){
    Scanner entrada = new Scanner(System.in);
        ConcurrentHashMap<Integer, String> mapa = new ConcurrentHashMap<>();

        for (int i = 1; i <= 2; i++) {
            System.out.print("ID: ");
            int id = entrada.nextInt();
            entrada.nextLine();
            System.out.print("Nombre: ");
            String nombre = entrada.nextLine();
            mapa.put(id, nombre);
        }

        System.out.println("Mapa concurrente: " + mapa);
}
}
