import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class deque {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        Queue<String> cola = new LinkedList<>();

        System.out.println("Ingrese 3 clientes en la cola:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Cliente " + (i + 1) + ": ");
            cola.add(entrada.nextLine());
        }

        System.out.println("Cola actual: " + cola);
        System.out.println("Atendiendo a: " + cola.poll());
        System.out.println("Cola después: " + cola);
    }
}
