import java.util.Scanner;

public class arrays{
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[3];

        System.out.println("Ingrese 3 números:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }

        System.out.println("Los números ingresados son:");
        for (int n : numeros) {
            System.out.println(n);
        }
    }
}