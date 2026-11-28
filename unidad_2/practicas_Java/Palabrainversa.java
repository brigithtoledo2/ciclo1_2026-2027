import java.util.Scanner;

public class Palabrainversa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabra = "";
        String res = "";

        System.out.println("Ingrese la palabra: ");
        palabra = sc.nextLine();
        
        for(int i = palabra.length()-1; i >= 0; i--){
            res = res + palabra.charAt(i);
        }
        System.out.println("La palabra inversa es: " + res);

        //System.out.println(palabra.trim().length()); no cuenta los espacios del medio
        //System.out.println(palabra.toUpeerCase().length()); hace las letras mayusculas
        //System.out.println(palabra.tolowerCase().length()); hace las letras minisculas
        //System.out.println(palabra.charArt()); muestra la letra que se puso en la posicion
        //por ejemplo palabra.charArt(1) "ana" 1 = a entonces muestra a
        sc.close();
    }
}