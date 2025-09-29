import java.util.Scanner;

public class matrices{
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        int[][] matriz = new int[3][3]; 

        System.out.println("Ingrese los valores de una matriz de 3*3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Elemento [" + (i + 1) + "][" + (j + 1) + "]: ");
                matriz[i][j] = entrada.nextInt();
            }
        }

        System.out.println("La matriz es:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}