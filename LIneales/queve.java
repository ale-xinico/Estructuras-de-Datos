import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class queve {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        Deque<String> deque = new LinkedList<>();

        System.out.println("Ingrese 2 palabras al frente:");
        for (int i = 0; i < 2; i++) {
            System.out.print("Palabra " + (i + 1) + ": ");
            deque.addFirst(entrada.nextLine());
        }

        System.out.println("Ingrese 2 palabras al final:");
        for (int i = 0; i < 2; i++) {
            System.out.print("Palabra " + (i + 1) + ": ");
            deque.addLast(entrada.nextLine());
        }

        System.out.println("Contenido del deque: " + deque);
        System.out.println("Quitando del frente: " + deque.removeFirst());
        System.out.println("Quitando del final: " + deque.removeLast());
        System.out.println("Deque final: " + deque);
    }
    }

