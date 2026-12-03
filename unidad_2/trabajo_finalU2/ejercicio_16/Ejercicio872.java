import java.util.Scanner;

public class Ejercicio872 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN_VENTA = 100;
        int MAX_VENTA = 5000;
        int MAX_GRUPOS = 3;
        int PRES_1 = 1500;
        int PRES_2 = 2000;
        int PRES_3 = 2500;
        int ESTRELLA = 4500;
        int GENERAL = 2000;
        float COM_ALTA = 0.10f;
        float COM_BASE = 0.05f;
        int opcion = 0, grupos = 0, total_reg = 0, presupuesto = 0, venta = 0, cat_v = 0;
        int grupo_mejor = 0, grupo_peor = 0;
        int suma_g = 0, rech_g = 0, max_g = 0, min_g = 0, cat_g = 0, cumplen_g = 0;
        float com_g = 0.0f, cump_g = 0.0f;
        int suma_t = 0, rech_t = 0, max_t = 0, min_t = 0, cat_t = 0, cumplen_t = 0;
        float com_t = 0.0f, promedio = 0.0f, mejor_cump = 0.0f, peor_cump = 0.0f, rech_p = 0.0f, cumplen_p = 0.0f;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\nSISTEMA DE CONTROL DE VENTAS COMERCIALES");
            System.out.println("Opción 1: Iniciar ejecución");
            System.out.println("Opción 2: Consultar informe general");
            System.out.println("Opción 3: Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    suma_t = 0;
                    rech_t = 0;
                    cumplen_t = 0;
                    com_t = 0;
                    mejor_cump = -1;
                    peor_cump = 101;
                    grupos = 0;

                    while (grupos < 1 || grupos > MAX_GRUPOS) {
                        System.out.println("\nIngrese la cantidad de grupos (de 1 a 3): ");
                        grupos = sc.nextInt();

                        if (grupos < 1 || grupos > MAX_GRUPOS) {
                            System.out.println("Error: intente de nuevo.");
                        }
                    }
                    total_reg = grupos * REGISTROS;

                    for (int g = 1; g <= grupos; g++) {
                        System.out.println(" \nGrupo " + g + ": ");

                        suma_g = 0;
                        rech_g = 0;
                        cumplen_g = 0;
                        com_g = 0;

                        if (g == 1) {
                            presupuesto = PRES_1;
                        } else if (g == 2) {
                            presupuesto = PRES_2;
                        } else {
                            presupuesto = PRES_3;
                        }

                        for (int r = 1; r <= REGISTROS; r++) {
                            venta = -1;

                            while (venta < MIN_VENTA || venta > MAX_VENTA) {
                                System.out.println("Ingrese el total vendido del registro " + r + ": ");
                                venta = sc.nextInt();

                                if (venta < MIN_VENTA || venta > MAX_VENTA) {
                                    rech_g++;
                                    System.out.println("Dato inválido: ingrese de nuevo.");
                                }
                            }
                            suma_g = suma_g + venta;

                            if (r == 1) {
                                max_g = venta;
                                min_g = venta;
                            }
                            if (venta > max_g) {
                                max_g = venta;
                            } else if (venta < min_g) {
                                min_g = venta;
                            }

                            if (venta >= presupuesto) {
                                cumplen_g++;
                                com_g = com_g + venta * COM_ALTA;
                                if (venta >= ESTRELLA) {
                                    cat_v = 4;
                                } else {
                                    cat_v = 3;
                                }
                            } else {
                                com_g = com_g + venta * COM_BASE;
                                if (venta < presupuesto / 2) {
                                    cat_v = 1;
                                } else {
                                    cat_v = 2;
                                }
                            }

                            switch (cat_v) {
                                case 1:
                                    System.out.println("Categoría de la venta: Crítica. ");
                                    break;
                                case 2:
                                    System.out.println("Categoría de la venta: Baja. ");
                                    break;
                                case 3:
                                    System.out.println("Categoría de la venta: Cumple el presupuesto. ");
                                    break;
                                case 4:
                                    System.out.println("Categoría de la venta: Estrella. ");
                                    break;
                            }
                        }

                        promedio = (float) suma_g / REGISTROS;
                        cump_g = cumplen_g * 100.0f / REGISTROS;
                        suma_t = suma_t + suma_g;
                        rech_t = rech_t + rech_g;
                        cumplen_t = cumplen_t + cumplen_g;
                        com_t = com_t + com_g;

                        if (cump_g > mejor_cump) {
                            mejor_cump = cump_g;
                            grupo_mejor = g;
                        }
                        if (cump_g < peor_cump) {
                            peor_cump = cump_g;
                            grupo_peor = g;
                        }

                        if (promedio < presupuesto) {
                            cat_g = 1;
                        } else if (promedio < presupuesto * 1.5f) {
                            cat_g = 2;
                        } else {
                            cat_g = 3;
                        }

                        if (g == 1) {
                            max_t = max_g;
                            min_t = min_g;
                        }
                        if (max_g > max_t) {
                            max_t = max_g;
                        }
                        if (min_g < min_t) {
                            min_t = min_g;
                        }

                        System.out.println("\nINFORME PARCIAL GRUPO " + g);
                        System.out.println("Presupuesto por vendedor: $" + presupuesto);
                        System.out.println("Total vendido: $" + suma_g);
                        System.out.println("Promedio de ventas: $" + promedio);
                        System.out.println("Máximo: $" + max_g);
                        System.out.println("Mínimo: $" + min_g);
                        System.out.println("Rechazados: " + rech_g);
                        System.out.println("Cumplen el presupuesto: " + cumplen_g + " (" + cump_g + "%)");
                        System.out.println("Comisión total: $" + com_g);

                        switch (cat_g) {
                            case 1:
                                System.out.println("Categoría: Por debajo del presupuesto. ");
                                break;
                            case 2:
                                System.out.println("Categoría: Cumple el presupuesto. ");
                                break;
                            case 3:
                                System.out.println("Categoría: Supera el presupuesto. ");
                                break;
                        }
                    }
                    break;

                case 2:
                    if (total_reg > 0) {
                        promedio = (float) suma_t / total_reg;
                        rech_p = rech_t * 100.0f / (total_reg + rech_t);
                        cumplen_p = cumplen_t * 100.0f / total_reg;

                        if (promedio < GENERAL) {
                            cat_t = 1;
                        } else if (promedio < GENERAL * 1.5f) {
                            cat_t = 2;
                        } else {
                            cat_t = 3;
                        }

                        System.out.println("\nINFORME GENERAL ");
                        System.out.println("Registros válidos: " + total_reg);
                        System.out.println("Registros rechazados: " + rech_t);
                        System.out.println("Porcentaje de rechazados: " + rech_p);
                        System.out.println("Total vendido: $" + suma_t);
                        System.out.println("Promedio general: $" + promedio);
                        System.out.println("Máximo: $" + max_t);
                        System.out.println("Mínimo: $" + min_t);
                        System.out.println("Cumplen el presupuesto: " + cumplen_t + " (" + cumplen_p + "%)");
                        System.out.println("Comisión total: $" + com_t);

                        switch (cat_t) {
                            case 1:
                                System.out.println("Categoría general: Rendimiento por debajo del presupuesto. ");
                                break;
                            case 2:
                                System.out.println("Categoría general: Rendimiento dentro del presupuesto. ");
                                break;
                            case 3:
                                System.out.println("Categoría general: Rendimiento sobresaliente. ");
                                break;
                        }

                        if (grupos > 1) {
                            System.out.println("Comparación entre grupos: ");
                            System.out.println("Grupo con mayor cumplimiento: " + grupo_mejor + " (" + mejor_cump + "%)");
                            System.out.println("Grupo con menor cumplimiento: " + grupo_peor + " (" + peor_cump + "%)");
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