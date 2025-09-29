import java.util.PriorityQueue;
import java.util.Scanner;

public class priority_queve {
     public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        PriorityQueue<Integer> cola = new PriorityQueue<>();

        System.out.print("Ingresa 4 números: ");
        for (int i = 0; i < 4; i++) {
            cola.add(entrada.nextInt());
        }

        System.out.println("Números en orden de prioridad: ");
        while (!cola.isEmpty()) {
            System.out.println(cola.poll());
        }
    }
}
