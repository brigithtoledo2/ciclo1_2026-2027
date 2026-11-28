import java.util.Scanner;

public class Ejercicio423 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN = 0;
        int MAX = 1000;
        int POCO = 100;
        int MEDIO = 500;
        int SOBRESTOCK = 900;
        int productos = 0, categoria = 0;
        Scanner sc = new Scanner(System.in);

        while (productos < 1) {
            System.out.println("Ingrese la cantidad de productos: ");
            productos = sc.nextInt();
            
            if (productos < 1) {
                System.out.println("Error: Coloque al menos 1 producto.");
            }
        }

        for (int p = 1; p <= productos; p++) {
            System.out.println(" \nProducto " + p + ": ");

            int stock = 0, validos = 0, rechazados = 0, total = 0;
            float mayor = MIN, menor = MAX;
            float suma = 0.0f, promedio = 0.0f;


            for (int r = 1; r <= REGISTROS; r = r + 1) {
                
                do {
                    System.out.println("Ingrese el stock del registro " + r + " (en unidades): ");
                    stock = sc.nextInt();
                    
                    if (stock < MIN ||stock > MAX) {
                        rechazados++;
                        System.out.println("Stock inválido. Deben estar entre " + MIN + " y " + MAX + ".");
                    }
                
                } while (stock < MIN || stock > MAX);
                validos++;
                suma = suma + stock;
                
                if (stock < menor) {
                    menor = stock;
                } else if (stock > mayor) {
                    mayor = stock;
                }

                if (stock == MIN) {
                    System.out.println("Producto agotado. ");
                }
                    
                if (stock < POCO) {
                    categoria = 1;
                } else if (stock <= MEDIO) {
                    categoria = 2;
                } else if (stock >= SOBRESTOCK) {
                    categoria = 4;
                } else {
                    categoria = 3;
                }

                switch (categoria) {
                case 1:
                    System.out.println("Bajo nivel de stock. \n");
                    break;
                case 2:
                    System.out.println("Medio nivel de stock. \n");
                    break;
                case 3:
                    System.out.println("Alto nivel de stock. \n");
                    break;
                case 4:
                    System.out.println("Sobrestock. \n");
                    break;
                }
            } 
            promedio = suma / validos;
            total = validos + rechazados;

            System.out.println("INFORME DEL PRODUCTO");
            System.out.println("Total procesado: " + total);
            System.out.println("Cantidad de registros válidos: " + validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Promedio de stock: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);   

            if (promedio >= MEDIO) {
            System.out.println("Clasificación final: Inventario suficiente.");
            } else {
                System.out.println("Clasificación final: Inventario bajo.");
            }
        }    
        sc.close();   
    }
}