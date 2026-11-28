import java.util.Scanner;

public class Tokenizar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cadena = "ana, maria";
        String texto = "";

        for (int i = 0; i < cadena.length(); i++) {

        if (cadena.charAt(i) == ',') {
            System.out.println(texto);
            texto = "";
        } else texto = texto + cadena.charAt(i);
    }
    sc.close();
    }
}