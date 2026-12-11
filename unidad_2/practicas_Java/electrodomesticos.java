import java.util.Scanner;

public class electrodomesticos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int FOCO = 15;
        int TELE = 100;
        int COMPU = 300;
        int REFRI = 500;
        int MICRO = 1200;
        int LAVA = 1500;
        String electrodomestico = "";
        int horas = 0;
        int consumo = 0, potencia = 0,total = 0;

        do {
            System.out.println("Ingrese el tipo de electrodomestico: ");
            electrodomestico = sc.nextLine();

            if (electrodomestico.equalsIgnoreCase("salir")) {
                break;
            }

            System.out.println("Ingrese la cantidad de horas que permanece encendido:");
            horas = sc.nextInt();
            sc.nextLine();

            if (electrodomestico.equals("foco")) {
                potencia = FOCO;
            }
            if (electrodomestico.equals("television")) {
                potencia = TELE;
            }
            if (electrodomestico.equals("computadora")) {
                potencia = COMPU;
            }
            if (electrodomestico.equals("refrigerador")) {
                potencia = REFRI;
            }
            if (electrodomestico.equals("microondas")) {
                potencia = MICRO;
            }
            if (electrodomestico.equals("lavadora")) {
                potencia = LAVA;
            }

            consumo = potencia * horas / 1000;
            System.out.println("El electrodomestico es: " + electrodomestico);
            System.out.println("La cantidad de horas es: " + horas);
            System.out.println("El consumo es: " + consumo);

            total = total + consumo;
            System.out.println("El consumo total es: " + total);
            
        } while (!electrodomestico.equalsIgnoreCase("salir"));
        sc.close();
    }

}
    