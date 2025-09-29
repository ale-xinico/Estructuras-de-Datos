import java.util.LinkedList;
import java.util.Scanner;


public class linked_list {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        LinkedList<String> lista = new LinkedList<>();

        System.out.println("Ingrese 3 nombres:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Nombre " + (i + 1) + ": ");
            lista.add(entrada.nextLine());
        }

        System.out.println("Nombres en la lista: " + lista);
        
    }
}
