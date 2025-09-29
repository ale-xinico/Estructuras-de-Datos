import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class graph {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        Map<String, List<String>> grafo = new HashMap<>();

        System.out.print("Ingresa un nodo: ");
        String nodo = entrada.nextLine();
        System.out.print("Conéctalo con (separado por comas): ");
        String[] conexiones = entrada.nextLine().split(",");

        grafo.put(nodo, Arrays.asList(conexiones));

        System.out.println("Grafo: " + grafo);
    }
}
