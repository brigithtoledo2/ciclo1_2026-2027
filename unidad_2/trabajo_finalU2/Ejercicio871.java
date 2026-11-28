import java.util.Scanner;

public class Ejercicio871 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN_CALI = 0;
        int MAX_CALI = 100;
        int MAX_GRUPOS = 3;
        int UMBRAL_1 = 65;
        int UMBRAL_2 = 70;
        int UMBRAL_3 = 75;
        int SOBRESALIENTE = 90;
        int RECUPERACION = 50;
        int GENERAL = 70;
        int opcion = 0, grupos = 0, total_reg = 0, umbral = 0;
        int grupo_alto = 0, grupo_bajo = 0;
        int sobre_g = 0, aprob_g = 0, recup_g = 0, reprob_g = 0, cat_g = 0, rech_g = 0;
        int sobre_t = 0, aprob_t = 0, recup_t = 0, reprob_t = 0, rech_t = 0;
        float suma_g = 0.0f, max_g = 0.0f, min_g = 0.0f;
        float suma_t = 0.0f, max_t = 0.0f, min_t = 0.0f;
        float promedio = 0.0f, calificacion = 0.0f, alto_p = 0.0f, bajo_p = 0.0f, rech_p = 0.0f;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\nSISTEMA DE CALIFICACIONES ACADÉMICAS");
            System.out.println("Opción 1: Comenzar ejecución");
            System.out.println("Opción 2: Consultar informe general");
            System.out.println("Opción 3: Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    suma_t = 0;
                    rech_t = 0;
                    sobre_t = 0;
                    aprob_t = 0;
                    recup_t = 0;
                    reprob_t = 0;
                    alto_p = -1; 
                    bajo_p = MAX_CALI + 1;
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

                        suma_g = 0;
                        rech_g = 0;
                        sobre_g = 0;
                        aprob_g = 0;
                        recup_g = 0;
                        reprob_g = 0;

                        if (g == 1) {
                            umbral = UMBRAL_1;
                        } else if (g == 2) {
                            umbral = UMBRAL_2;
                        } else {
                            umbral = UMBRAL_3;
                        }

                        for (int r = 1; r <= REGISTROS; r++) {
                            calificacion = -1;

                            while (calificacion < MIN_CALI || calificacion > MAX_CALI) {
                                System.out.println("Ingrese el promedio de calificaciones del registro " + r + ": ");
                                calificacion = sc.nextFloat();

                                if (calificacion < MIN_CALI || calificacion > MAX_CALI) {
                                    rech_g++;
                                    System.out.println("Dato inválido: intente de nuevo.");
                                }
                            }
                            suma_g = suma_g + calificacion;

                            if (r == 1) {
                                max_g = calificacion;
                                min_g = calificacion;
                            }
                            if (calificacion > max_g) {
                                max_g = calificacion;
                            } else if (calificacion < min_g) {
                                min_g = calificacion;
                            }

                            if (calificacion >= SOBRESALIENTE) {
                                sobre_g++;
                            } else if (calificacion >= umbral) {
                                aprob_g++;
                            } else if (calificacion >= RECUPERACION) {
                                recup_g++;
                            } else {
                                reprob_g++;
                            }
                        }

                        promedio = (float) suma_g / REGISTROS;
                        suma_t = suma_t + suma_g;
                        rech_t = rech_t + rech_g;
                        sobre_t = sobre_t + sobre_g;
                        aprob_t = aprob_t + aprob_g;
                        recup_t = recup_t + recup_g;
                        reprob_t = reprob_t + reprob_g;

                        if (promedio > alto_p) {
                            alto_p = promedio;
                            grupo_alto = g;
                        }
                        if (promedio < bajo_p) {
                            bajo_p = promedio;
                            grupo_bajo = g;
                        }

                        if (promedio < umbral) {
                            cat_g = 1;
                        } else if (promedio < SOBRESALIENTE) {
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
                        System.out.println("Umbral de aprobación: " + umbral);
                        System.out.println("Total de calificaciones: " + suma_g);
                        System.out.println("Promedio: " + promedio);
                        System.out.println("Máximo: " + max_g);
                        System.out.println("Mínimo: " + min_g);
                        System.out.println("Rechazados: " + rech_g);
                        System.out.println("Sobresalientes: " + sobre_g);
                        System.out.println("Aprobados: " + aprob_g);
                        System.out.println("En recuperación: " + recup_g);
                        System.out.println("Reprobados: " + reprob_g);

                        switch (cat_g) {
                            case 1:
                                System.out.println("Categoría: Grupo por debajo del umbral. ");
                                break;
                            case 2:
                                System.out.println("Categoría: Grupo aprobado. ");
                                break;
                            case 3:
                                System.out.println("Categoría: Grupo sobresaliente. ");
                                break;
                        }
                    }
                    break;

                case 2:
                    if (total_reg > 0) {
                        promedio = (float) suma_t / total_reg;
                        rech_p = rech_t * 100.0f / (total_reg + rech_t);

                        System.out.println("\nINFORME GENERAL ");
                        System.out.println("Registros válidos: " + total_reg);
                        System.out.println("Registros rechazados: " + rech_t);
                        System.out.println("Porcentaje de rechazados: " + rech_p);
                        System.out.println("Total de calificaciones: " + suma_t);
                        System.out.println("Promedio general: " + promedio);
                        System.out.println("Máximo: " + max_t);
                        System.out.println("Mínimo: " + min_t);
                        System.out.println("Sobresalientes: " + sobre_t);
                        System.out.println("Aprobados: " + aprob_t);
                        System.out.println("En recuperación: " + recup_t);
                        System.out.println("Reprobados: " + reprob_t);

                        if (promedio < GENERAL) {
                            System.out.println("Resultado general: Los estudiantes necesitan reforzar su aprendizaje.");
                        } else {
                            System.out.println("Resultado general: Los estudiantes tienen un buen aprendizaje.");
                        }

                        if (grupos > 1) {
                            System.out.println("Comparación entre grupos: ");
                            System.out.println("Grupo con mejor promedio: " + grupo_alto);
                            System.out.println("Grupo con menor promedio: " + grupo_bajo);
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