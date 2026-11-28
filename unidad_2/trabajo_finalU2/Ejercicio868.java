import java.util.Scanner;

public class Ejercicio868 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN_IMPORTE = 1;
        int MAX_IMPORTE = 10000;
        int MAX_GRUPOS = 3;
        int MEDIO = 2000;
        int GRANDE = 6000;
        float IVA = 0.15f;
        int opcion = 0, importe = 0, grupos = 0, total_reg = 0;
        int may_total = 0, men_total = 0, grupo_mayor = 0, grupo_menor = 0;
        int total_grup = 0, rechazados_grup = 0, categoria_grup = 0, max_grup = 0, min_grup = 0;
        int total_gen = 0, rechazados_gen = 0, max_gen = 0, min_gen = 0;
        float iva_grup = 0.0f, iva_gen = 0.0f, promedio = 0.0f, total = 0.0f, rechazados_prom = 0.0f;
        Scanner sc = new Scanner(System.in);

        do {
        System.out.println("\nSISTEMA DE CONTROL DE FACTURAS");
        System.out.println("Opción 1: Nueva ejecución");
        System.out.println("Opción 2: Consultar informe general");
        System.out.println("Opción 3: Salir");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                total_gen = 0;
                rechazados_gen = 0;
                may_total = -1;
                men_total = REGISTROS * MAX_IMPORTE + 1;
                grupos = 0;

                while (grupos < 1 || grupos > MAX_GRUPOS) {
                System.out.println("\nIngrese la cantidad de grupos (de 1 a 3): ");
                grupos = sc.nextInt();
            
                if (grupos < 1 || grupos > MAX_GRUPOS) {
                    System.out.println("Error: ingrese de nuevo.");
                }
            }
            total_reg = grupos * REGISTROS;
        
            for (int g = 1; g <= grupos; g++) {
                System.out.println(" \nGrupo " + g + ": ");

                total_grup = 0;
                rechazados_grup = 0;
                categoria_grup = 0;
                
                for (int r = 1; r <= REGISTROS; r++) {
                    importe = -1;
                    
                    while (importe < MIN_IMPORTE || importe > MAX_IMPORTE) {
                        System.out.println("Ingrese el importe de la factura del registro " + r + ": ");
                        importe = sc.nextInt();
                        
                        if (importe < MIN_IMPORTE || importe > MAX_IMPORTE) {
                            rechazados_grup++;
                            System.out.println("Dato inválido: coloque de nuevo.");
                        }
                    }
                    total_grup = total_grup + importe;

                    if (r == 1) {
                        max_grup = importe;
                        min_grup = importe;
                    }
                    if (importe > max_grup) {
                        max_grup = importe;
                    } else if (importe < min_grup) {
                        min_grup = importe;
                    }
                }

                promedio = (float) total_grup / REGISTROS;
                iva_grup = total_grup * IVA;
                total_gen = total_gen + total_grup;
                rechazados_gen = rechazados_gen + rechazados_grup;
                iva_gen = iva_gen + iva_grup;

                if (total_grup > may_total) {
                    may_total = total_grup;
                    grupo_mayor = g;
                } 
                if (total_grup < men_total) {
                    men_total = total_grup;
                    grupo_menor = g;    
                }

                if (promedio < MEDIO) {
                    categoria_grup = 1;
                } else if (promedio < GRANDE) {
                    categoria_grup = 2;
                } else {
                    categoria_grup = 3;
                }

                if (g == 1) {
                    max_gen = max_grup;
                    min_gen = min_grup;
                }
                if (max_grup > max_gen) {
                    max_gen = max_grup; 
                }
                if (min_grup < min_gen) {
                    min_gen = min_grup; 
                }

                total = total_grup + iva_grup;

                System.out.println("\nINFORME PARCIAL GRUPO " + g);
                System.out.println("Subtotal: $" + total_grup);
                System.out.println("IVA: $" + iva_grup);
                System.out.println("Total a pagar: $" + total);
                System.out.println("Promedio: $" + promedio);
                System.out.println("Máximo: $" + max_grup);
                System.out.println("Mínimo: $" + min_grup);
                System.out.println("Rechazados: " + rechazados_grup);

                switch (categoria_grup) {
                    case 1:
                        System.out.println("Categoría: Facturas pequeñas. ");
                        break;
                    case 2:
                        System.out.println("Categoría: Facturas medianas. ");    
                        break;
                    case 3:
                        System.out.println("Categoría: Facturas grandes. ");    
                        break;
                }
            }
                break;

            case 2:
                if (total_reg > 0) { 
                    promedio = (float) total_gen / total_reg;
                    rechazados_prom = rechazados_gen * 100.0f / (total_reg + rechazados_gen);
                    total = total_gen + iva_gen;

                    System.out.println("\nINFORME GENERAL ");
                    System.out.println("Registros válidos: " + total_reg);
                    System.out.println("Registros rechazados: " + rechazados_gen);
                    System.out.println("Porcentaje de rechazados: " + rechazados_prom);
                    System.out.println("Subtotal: $" + total_gen);
                    System.out.println("IVA: $" + iva_gen);
                    System.out.println("Total a pagar: $" + total);
                    System.out.println("Promedio general: $" + promedio);
                    System.out.println("Máximo: $" + max_gen);
                    System.out.println("Mínimo: $" + min_gen);

                    if (promedio < MAX_IMPORTE) {
                        System.out.println("Categoría general: Facturas pequeñas.");
                    } else {
                        System.out.println("Categoría general: Facturas grandes.");
                    }
                    
                    if (grupos > 1) {
                        System.out.println("Comparación entre grupos: ");
                        System.out.println("Grupo con más importe: " + grupo_mayor);
                        System.out.println("Grupo con menos importe: " + grupo_menor);   
                    }

                } else {
                    System.out.println("No hay datos: Use la opción 1. ");
                }
                break;

            case 3:
                System.out.println("Programa finalizado. ");
                break;
            default:
                System.out.println("Opción inválida. ");
                break;
            }
    } while (opcion != 3);
    sc.close();
}
}
