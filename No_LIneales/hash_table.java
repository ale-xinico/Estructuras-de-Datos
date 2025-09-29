import java.util.Hashtable;
import java.util.Scanner;

public class hash_table {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        Hashtable<String, String> diccionario = new Hashtable<>();

        System.out.print("Palabra: ");
        String palabra = entrada.nextLine();
        System.out.print("Traducción: ");
        String traduccion = entrada.nextLine();

        diccionario.put(palabra, traduccion);
        System.out.println("Diccionario: " + diccionario);
    }
}
