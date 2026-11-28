import java.util.Scanner;

public class Coordenadas {

    public float trasformarTextoNumero(String cadena) {
        String num = "";

        for (int j = 0; j < cadena.length(); j++) {
            if (Character.isDigit(cadena.charAt(j)) || cadena.charAt(j) == '.')
                num = num + cadena.charAt(j);
        }
        return Float.parseFloat(num);
    }

    public static void main(String[] args) {
        String cadena = "";
        float x = 0.0f;
        float y = 0.0f;
        float r, theta = 0.0f;
        String aux = "";
        String rumbo = "";
        Scanner sc = new Scanner(System.in);
        Coordenadas rp = new Coordenadas();

        do {
            System.out.println("Ingrese (x, y) o 'salir': ");
            cadena = sc.nextLine();

            if (!cadena.trim().equalsIgnoreCase("salir")) {
                x = 0.0f;
                y = 0.0f;
                aux = "";

                for (int i = 0; i < cadena.length(); i++) {
                    if (cadena.charAt(i) == ',') {
                        x = rp.trasformarTextoNumero(aux);
                        aux = "";
                    } else {
                        aux = aux + cadena.charAt(i);
                    }
                }
                y = rp.trasformarTextoNumero(aux);
                r = (float) Math.sqrt((x * x) + (y * y));
                theta = (float) Math.toDegrees(Math.atan2(y, x));

                if (theta < 0) {
                    theta = theta + 360;
                }

                if (x == 0 && y == 0) {
                    rumbo = "Origen";
                } else if (y == 0) {
                    if (x > 0) {
                        rumbo = "Este (E)";
                    } else {
                        rumbo = "Oeste (0)";
                    }

                } else if (x == 0) {
                    if (y > 0) {
                        rumbo = "Norte (N)";
                    } else {
                        rumbo = "Sur (S)";
                    }
                    
                } else if (x > 0 && y > 0) {
                    rumbo = "Noreste (NE)";
                } else if (x < 0 && y > 0) {
                    rumbo = "Noroeste (NO)";
                } else if (x < 0 && y < 0) {
                    rumbo = "Suroeste (SO)";
                } else {
                    rumbo = "Sureste (SE)";
                }

                System.out.println("x: " + x + " y: " + y);
                System.out.println("Radio: " + r + " Theta: " + theta + " grados");
                System.out.println("Rumbo: " + rumbo);
            }
            
        } while (!cadena.trim().equalsIgnoreCase("salir"));

        sc.close();
    }
}