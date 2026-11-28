import java.util.Scanner;

public class Ejercicio418 {
    public static void main(String[] args) {
        int REGISTROS = 12;
        int MIN = 1;
        int MAX = 10000;
        int MEDIO = 100;
        int ALTO = 1000;
        int MUY_ALTO = 5000;    
        float IVA = 0.15f;    
        int facturas = 0, validos = 0, rechazados = 0, total = 0, categoria = 0;
        float mayor = MIN, menor = MAX;
        float importe = 0.0f, suma = 0.0f, impuesto = 0.0f, total_impuestos = 0.0f, promedio = 0.0f;
        Scanner sc = new Scanner(System.in);

        while (facturas < 1) {
            System.out.println("Ingrese la cantidad de facturas: ");
            facturas = sc.nextInt();
            
            if (facturas < 1) {
                System.out.println("Cantidad inválida. Debe ser al menos 1 dólar.");
            }
        }

        for (int f = 1; f <= facturas; f = f + 1) {
            System.out.println(" \nFactura " + f + ": ");

            for (int r = 1; r <= REGISTROS; r = r + 1) {
                
                do {
                    System.out.println("Ingrese el importe del registro " + r + " (en dolares): ");
                    importe = sc.nextFloat();
                    
                    if (importe < MIN || importe > MAX) {
                        rechazados++;
                        System.out.println("Importe inválido. Deben estar entre " + MIN + " y " + MAX + ".");
                    }
                
                } while (importe < MIN || importe > MAX);
                validos++;
                suma = suma + importe;
                impuesto = importe * IVA;
                total_impuestos = total_impuestos + impuesto;
                
                if (importe > mayor) {
                    mayor = importe;
                }
                if (importe < menor) {
                    menor = importe;
                }
                    
                if (importe < MEDIO) {
                    categoria = 1;
                } else if (importe <= ALTO) {
                    categoria = 2;
                } else if (importe >= MUY_ALTO) {
                    categoria = 4;
                } else {
                    categoria = 3;
                }

                switch (categoria) {
                case 1:
                    System.out.println("Nivel bajo de importe. \n");
                    break;
                case 2:
                    System.out.println("Nivel medio de importe. \n");
                    break;
                case 3:
                    System.out.println("Nivel alto de importe. \n");
                    break;
                case 4:
                    System.out.println("Nivel muy alto de importe. \n");
                    break;
                }
            }    
        }       

        promedio = suma / validos;
        total = validos + rechazados;

        System.out.println("INFORME DE FACTURAS");
        System.out.println("Total procesado: " + total);
        System.out.println("Cantidad de registros válidos: " + validos);
        System.out.println("Cantidad de registros rechazados: " + rechazados);
        System.out.println("Promedio de importes: " + promedio);
        System.out.println("Mayor valor: " + mayor);
        System.out.println("Menor valor: " + menor);
        System.out.println("Total de impuestos: " + total_impuestos);

        if (promedio >= ALTO) {
            System.out.println("Clasificación final: Nivel alto de importes facturados.");
        } else {
            System.out.println("Clasificación final: Nivel bajo de importes facturados.");
        }

        sc.close();
    }
}
