import java.util.Scanner;
import java.util.TreeSet;

public class tree {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        TreeSet<Integer> numeros = new TreeSet<>();

        System.out.print("Ingresa 5 números: ");
        for (int i = 0; i < 5; i++) {
            numeros.add(entrada.nextInt());
        }

        System.out.println("Números ordenados: " + numeros);
    }
}
