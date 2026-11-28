import java.util.Scanner;

public class Ejercicio870 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN_PAQ = 0;
        int MAX_PAQ = 500;
        int MAX_GRUPOS = 3;
        int META_1 = 150;
        int META_2 = 250;
        int META_3 = 350;
        int RECORD = 450;
        int META_GENERAL = 250;
        int opcion = 0, grup = 0, total_reg = 0, meta = 0, paquetes = 0;
        int grupo_mejor = 0, grupo_peor = 0, mejor_suma = 0, peor_suma = 0;
        int suma_grup = 0, cat_grup = 0, rech_grup = 0, max_grup = 0, min_grup = 0;
        int cumplen_grup = 0, record_grup = 0, sinEntrega_grup = 0;
        int suma_gen = 0, rech_gen = 0, max_gen = 0, min_gen = 0;
        int cumplen_gen = 0, record_gen = 0, sinEntrega_gen = 0;
        float promedio = 0.0f, rech_p = 0.0f, cumplen_p = 0.0f, record_p = 0.0f;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\nSISTEMA DE DISTRIBUCIÓN LOGÍSTICA");
            System.out.println("Opción 1: Comenzar ejecución");
            System.out.println("Opción 2: Consultar informe general");
            System.out.println("Opción 3: Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    suma_gen = 0;
                    rech_gen = 0;
                    cumplen_gen = 0;
                    record_gen = 0;
                    sinEntrega_gen = 0;
                    mejor_suma = -1; 
                    peor_suma = REGISTROS * MAX_PAQ + 1;
                    grup = 0;

                    while (grup < 1 || grup > MAX_GRUPOS) {
                        System.out.println("\nIngrese la cantidad de grupos (de 1 a 3): ");
                        grup = sc.nextInt();

                        if (grup < 1 || grup > MAX_GRUPOS) {
                            System.out.println("Error: intente de nuevo.");
                        }
                    }
                    total_reg = grup * REGISTROS;

                    for (int g = 1; g <= grup; g++) {
                        System.out.println(" \nGrupo " + g + ": ");

                        suma_grup = 0;
                        rech_grup = 0;
                        cumplen_grup = 0;
                        record_grup = 0;
                        sinEntrega_grup = 0;

                        if (g == 1) {
                            meta = META_1;
                        } else if (g == 2) {
                            meta = META_2;
                        } else {
                            meta = META_3;
                        }

                        for (int r = 1; r <= REGISTROS; r++) {
                            paquetes = -1;

                            while (paquetes < MIN_PAQ || paquetes > MAX_PAQ) {
                                System.out.println("Ingrese las entregas del registro " + r + ": ");
                                paquetes = sc.nextInt();

                                if (paquetes < MIN_PAQ || paquetes > MAX_PAQ) {
                                    rech_grup++;
                                    System.out.println("Dato inválido: ingrese de nuevo.");
                                }
                            }
                            suma_grup = suma_grup + paquetes;

                            if (r == 1) {
                                max_grup = paquetes;
                                min_grup = paquetes;
                            }
                            if (paquetes > max_grup) {
                                max_grup = paquetes;
                            } else if (paquetes < min_grup) {
                                min_grup = paquetes;
                            }

                            if (paquetes >= RECORD) {
                                cumplen_grup++;
                                record_grup++;
                            } else if (paquetes >= meta) {
                                cumplen_grup++;
                            } else if (paquetes == 0) {
                                sinEntrega_grup++;
                            }
                        }

                        promedio = (float) suma_grup / REGISTROS;
                        suma_gen = suma_gen + suma_grup;
                        rech_gen = rech_gen + rech_grup;
                        cumplen_gen = cumplen_gen + cumplen_grup;
                        record_gen = record_gen + record_grup;
                        sinEntrega_gen = sinEntrega_gen + sinEntrega_grup;

                        if (suma_grup > mejor_suma) {
                            mejor_suma = suma_grup;
                            grupo_mejor = g;
                        }
                        if (suma_grup < peor_suma) {
                            peor_suma = suma_grup;
                            grupo_peor = g;
                        }

                        if (promedio < meta) {
                            cat_grup = 1;
                        } else if (promedio < RECORD) {
                            cat_grup = 2;
                        } else {
                            cat_grup = 3;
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

                        System.out.println("\nINFORME PARCIAL GRUPO " + g);
                        System.out.println("Meta de entregas: " + meta);
                        System.out.println("Total de paquetes: " + suma_grup);
                        System.out.println("Promedio: " + promedio);
                        System.out.println("Máximo: " + max_grup);
                        System.out.println("Mínimo: " + min_grup);
                        System.out.println("Rechazados: " + rech_grup);
                        System.out.println("Registros que cumplen la meta: " + cumplen_grup);
                        System.out.println("Registros récord: " + record_grup);
                        System.out.println("Registros sin entregas: " + sinEntrega_grup);

                        switch (cat_grup) {
                            case 1:
                                System.out.println("Categoría: No cumple la meta. ");
                                break;
                            case 2:
                                System.out.println("Categoría: Cumple la meta. ");
                                break;
                            case 3:
                                System.out.println("Categoría: Supera la meta. ");
                                break;
                        }
                    }
                    break;

                case 2:
                    if (total_reg > 0) {
                        promedio = (float) suma_gen / total_reg;
                        rech_p = rech_gen * 100.0f / (total_reg + rech_gen);
                        cumplen_p = cumplen_gen * 100.0f / total_reg;
                        record_p = record_gen * 100.0f / total_reg;

                        System.out.println("\nINFORME GENERAL ");
                        System.out.println("Registros válidos: " + total_reg);
                        System.out.println("Registros rechazados: " + rech_gen);
                        System.out.println("Porcentaje de rechazados: " + rech_p);
                        System.out.println("Total de paquetes: " + suma_gen);
                        System.out.println("Promedio general: " + promedio);
                        System.out.println("Máximo: " + max_gen);
                        System.out.println("Mínimo: " + min_gen);
                        System.out.println("Registros que cumplen la meta: " + cumplen_gen + " (" + cumplen_p + "%)");
                        System.out.println("Registros récord: " + record_gen + " (" + record_p + "%)");
                        System.out.println("Registros sin entregas: " + sinEntrega_gen);

                        if (promedio < META_GENERAL) {
                            System.out.println("Resultado general: Cumplimiento de entregas por mejorar.");
                        } else {
                            System.out.println("Resultado general: Cumplimiento de entregas adecuado.");
                        }

                        if (grup > 1) {
                            System.out.println("Comparación entre grupos: ");
                            System.out.println("Grupo con más paquetes: " + grupo_mejor);
                            System.out.println("Grupo con menos paquetes: " + grupo_peor);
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