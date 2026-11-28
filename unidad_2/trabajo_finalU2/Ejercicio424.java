import java.util.Scanner;

public class Ejercicio424 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN = 0;
        int MAX = 10000;
        int BAJO = 500;
        int MEDIO = 3500;
        int ELEVADO = 8000;
        int clientes = 0, categoria = 0;
        Scanner sc = new Scanner(System.in);

        while (clientes < 1) {
            System.out.println("Ingrese la cantidad de clientes: ");
            clientes = sc.nextInt();
            
            if (clientes < 1) {
                System.out.println("Error: Coloque desde 1 cliente en adelante.");
            }
        }

        for (int c = 1; c <= clientes; c++) {
            System.out.println(" \nCliente " + c + ": ");

            int validos = 0, rechazados = 0, total = 0;
            float mayor = MIN, menor = MAX;
            float saldo = 0.0f, suma = 0.0f, promedio = 0.0f;


            for (int r = 1; r <= REGISTROS; r = r + 1) {
                
                do {
                    System.out.println("Ingrese el saldo del registro " + r + " (en dólares): ");
                    saldo = sc.nextFloat();
                    
                    if (saldo < MIN || saldo > MAX) {
                        rechazados++;
                        System.out.println("Saldo inválido. Deben estar entre " + MIN + " y " + MAX + ".");
                    }
                
                } while (saldo < MIN || saldo > MAX);
                validos++;
                suma = suma + saldo;
                
                if (saldo < menor) {
                    menor = saldo;
                } else if (saldo > mayor) {
                    mayor = saldo;
                }

                if (saldo == MIN) {
                    System.out.println("Cuenta sin fondos. ");
                }

                if (saldo >= BAJO) {
                    System.out.println("Saldo suficiente. ");
                } else {
                    System.out.println("Saldo insuficiente. ");
                }
                    
                if (saldo < BAJO) {
                    categoria = 1;
                } else if (saldo <= MEDIO) {
                    categoria = 2;
                } else if (saldo >= ELEVADO) {
                    categoria = 4;
                } else {
                    categoria = 3;
                }

                switch (categoria) {
                case 1:
                    System.out.println("Tiene un nivel de saldo bajo. \n");
                    break;
                case 2:
                    System.out.println("Tiene un nivel de saldo medio. \n");
                    break;
                case 3:
                    System.out.println("Tiene un nivel de saldo elevado. \n");
                    break;
                case 4:
                    System.out.println("Tiene un nivel de saldo muy elevado. \n");
                    break;
                }
            } 
            promedio = suma / validos;
            total = validos + rechazados;

            System.out.println("INFORME DEL CLIENTE");
            System.out.println("Total procesado: " + total);
            System.out.println("Cantidad de registros válidos: " + validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Promedio de saldos: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);   

            if (promedio >= MEDIO) {
            System.out.println("Clasificación final: Tiene una situación financiera favorable.");
            } else {
                System.out.println("Clasificación final: Tiene una situación financiera desfavorable.");
            }
        }    
        sc.close();   
    }
}