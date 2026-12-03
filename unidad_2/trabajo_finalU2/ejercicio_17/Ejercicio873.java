import java.util.Scanner;

public class Ejercicio873 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN_STOCK = 0;
        int MAX_STOCK = 1000;
        int MAX_GRUPOS = 3;
        int MINIMO_1 = 100;
        int MINIMO_2 = 150;
        int MINIMO_3 = 200;
        int opcion = 0, cantidad = 0, total_prod = 0, minimo = 0, stock = 0;
        int bodega_mayor = 0, bodega_menor = 0, total_mayor = 0, total_menor = 0;
        int acum_bod = 0, malos_bod = 0, tope_bod = 0, piso_bod = 0;
        int cumplen_bod = 0, agotados_bod = 0;
        int acum_glob = 0, malos_glob = 0, tope_glob = 0, piso_glob = 0;
        int cumplen_glob = 0, agotados_glob = 0;
        float prom_glob = 0.0f, malos_p = 0.0f, cumplen_p = 0.0f, agotados_p = 0.0f, prom_bod = 0.0f;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\nSISTEMA DE ADMINISTRACIÓN DE INVENTARIO");
            System.out.println("Opción 1: Iniciar ejecución");
            System.out.println("Opción 2: Consultar informe general");
            System.out.println("Opción 3: Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    acum_glob = 0; 
                    malos_glob = 0; 
                    cumplen_glob = 0; 
                    agotados_glob = 0; 
                    total_mayor = -1; 
                    total_menor = REGISTROS * MAX_STOCK + 1; 
                    cantidad = 0;

                    while (cantidad < 1 || cantidad > MAX_GRUPOS) {
                        System.out.println("\nIngrese la cantidad de grupos (de 1 a 3): ");
                        cantidad = sc.nextInt();

                        if (cantidad < 1 || cantidad > MAX_GRUPOS) {
                            System.out.println("Error: ingrese de nuevo.");
                        }
                    }
                    total_prod = cantidad * REGISTROS;

                    for (int c = 1; c <= cantidad; c++) {
                        System.out.println(" \nGrupo " + c + ": ");

                        acum_bod = 0; 
                        malos_bod = 0; 
                        cumplen_bod = 0; 
                        agotados_bod = 0;

                        if (c == 1) {
                            minimo = MINIMO_1;
                        } else if (c == 2) {
                            minimo = MINIMO_2;
                        } else {
                            minimo = MINIMO_3;
                        }

                        for (int r = 1; r <= REGISTROS; r++) {
                            stock = -1;

                            while (stock < MIN_STOCK || stock > MAX_STOCK) {
                                System.out.println("Ingrese el stock del producto " + r + ": ");
                                stock = sc.nextInt();

                                if (stock < MIN_STOCK || stock > MAX_STOCK) {
                                    malos_bod++;
                                    System.out.println("Dato inválido: ingrese de nuevo.");
                                }
                            }
                            acum_bod = acum_bod + stock;

                            if (r == 1) {
                                tope_bod = stock;
                                piso_bod = stock;
                            }
                            if (stock > tope_bod) {
                                tope_bod = stock;
                            } else if (stock < piso_bod) {
                                piso_bod = stock;
                            }

                            if (stock >= minimo) {
                                cumplen_bod++;
                                System.out.println("Categoría del producto: Suficiente. ");
                            } else {
                                if (stock == 0) {
                                    agotados_bod++;
                                    System.out.println("Categoría del producto: Agotado. ");
                                } else {
                                    System.out.println("Categoría del producto: Stock bajo. ");
                                }
                            }
                        }

                        prom_bod = (float) acum_bod / REGISTROS; 
                        acum_glob = acum_glob + acum_bod; 
                        malos_glob = malos_glob + malos_bod; 
                        cumplen_glob = cumplen_glob + cumplen_bod; 
                        agotados_glob = agotados_glob + agotados_bod;

                        if (acum_bod > total_mayor) {
                            total_mayor = acum_bod;
                            bodega_mayor = c;
                        }
                        if (acum_bod < total_menor) {
                            total_menor = acum_bod;
                            bodega_menor = c;
                        }

                        if (c == 1) {
                            tope_glob = tope_bod;
                            piso_glob = piso_bod;
                        }
                        if (tope_bod > tope_glob) {
                            tope_glob = tope_bod;
                        }
                        if (piso_bod < piso_glob) {
                            piso_glob = piso_bod;
                        }

                        System.out.println("\nINFORME PARCIAL GRUPO " + c);
                        System.out.println("Stock mínimo por producto: " + minimo); 
                        System.out.println("Total en existencias: " + acum_bod); 
                        System.out.println("Promedio de stock: " + prom_bod); 
                        System.out.println("Máximo: " + tope_bod); 
                        System.out.println("Mínimo: " + piso_bod); 
                        System.out.println("Rechazados: " + malos_bod); 
                        System.out.println("Productos con stock suficiente: " + cumplen_bod); 
                        System.out.println("Productos agotados: " + agotados_bod);

                        if (prom_bod < minimo) {
                            System.out.println("Categoría: Stock insuficiente. ");
                        } else {
                            System.out.println("Categoría: Stock suficiente. ");
                        }
                    }
                    break;

                case 2:
                    if (total_prod > 0) {
                        prom_glob = (float) acum_glob / total_prod; 
                        malos_p = malos_glob * 100.0f / (total_prod + malos_glob); 
                        cumplen_p = cumplen_glob * 100.0f / total_prod; 
                        agotados_p = agotados_glob * 100.0f / total_prod;

                        System.out.println("\nINFORME GENERAL ");
                        System.out.println("Registros válidos: " + total_prod);
                        System.out.println("Registros rechazados: " + malos_glob);
                        System.out.println("Porcentaje de rechazados: " + malos_p);
                        System.out.println("Total en existencias: " + acum_glob);
                        System.out.println("Promedio general: " + prom_glob);
                        System.out.println("Máximo: " + tope_glob);
                        System.out.println("Mínimo: " + piso_glob);
                        System.out.println("Productos con stock suficiente: " + cumplen_glob + " (" + cumplen_p + "%)"); 
                        System.out.println("Productos agotados: " + agotados_glob + " (" + agotados_p + "%)");

                        if (cumplen_p < 50) {
                            System.out.println("Categoría general: Inventario deficiente. ");
                        } else {
                            System.out.println("Categoría general: Inventario adecuado. ");
                        }

                        if (cantidad > 1) {
                            System.out.println("Comparación entre grupos: ");
                            System.out.println("Grupo con más existencias: " + bodega_mayor);
                            System.out.println("Grupo con menos existencias: " + bodega_menor);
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