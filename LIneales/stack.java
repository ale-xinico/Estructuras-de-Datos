import java.util.Scanner;
import java.util.Stack;

public class stack {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        Stack<String> pila = new Stack<>();

        System.out.println("Ingrese 3 colores para la pila:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Color " + (i + 1) + ": ");
            pila.push(entrada.nextLine());
        }

        System.out.println("Pila actual: " + pila);
        System.out.println("Sacando de la pila: " + pila.pop());
        System.out.println("Ahora la pila es: " + pila);

    }

}
