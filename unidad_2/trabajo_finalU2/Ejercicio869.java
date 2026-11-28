import java.util.Scanner;

public class Ejercicio869 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN_PUNTOS = 0;
        int MAX_PUNTOS = 100;
        int MAX_GRUPOS = 3;
        int NOTA_1 = 60;
        int NOTA_2 = 70;
        int NOTA_3 = 80;
        int EXCELENTE = 90;
        int NOTA_MENOR = 70;
        int opcion = 0, cant_grup = 0, total_reg = 0, nota_min;
        int grupo_mayor = 0, grupo_menor = 0, rechazados_gen = 0;
        int rechazados_grup = 0, categoria_grup = 0;
        int aprobados_grup = 0, excelentes_grup = 0;
        int aprobados_gen = 0, excelentes_gen = 0;
        float total_gen = 0, max_gen = 0, min_gen = 0;
        float mayor = 0.0f, menor = 0.0f, total_grup = 0.0f, max_grup = 0.0f, min_grup = 0.0f; 
        float puntos = 0.0f, promedio = 0.0f, rechazados_p = 0.0f, aprobados_p = 0.0f, excelentes_p = 0.0f;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\nSISTEMA DE CONTROL DE EVALUACIONES");
            System.out.println("Opción 1: Iniciar ejecución");
            System.out.println("Opción 2: Consultar informe general");
            System.out.println("Opción 3: Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    total_gen = 0;
                    rechazados_gen = 0;
                    aprobados_gen = 0;
                    excelentes_gen = 0;
                    mayor = -1;
                    menor = REGISTROS * MAX_PUNTOS + 1;
                    cant_grup = 0;

                    while (cant_grup < 1 || cant_grup > MAX_GRUPOS) {
                        System.out.println("\nIngrese la cantidad de grupos (de 1 a 3): ");
                        cant_grup = sc.nextInt();

                        if (cant_grup < 1 || cant_grup > MAX_GRUPOS) {
                            System.out.println("Error: intente de nuevo.");
                        }
                    }
                    total_reg = cant_grup * REGISTROS;

                    for (int c = 1; c <= cant_grup; c++) {
                        System.out.println(" \nGrupo " + c + ": ");

                        total_grup = 0;
                        rechazados_grup = 0;
                        aprobados_grup = 0;
                        excelentes_grup = 0;

                        if (c == 1) {
                            nota_min = NOTA_1;
                        } else if (c == 2) {
                            nota_min = NOTA_2;
                        } else {
                            nota_min = NOTA_3;
                        }

                        for (int r = 1; r <= REGISTROS; r++) {
                            puntos = -1;

                            while (puntos < MIN_PUNTOS || puntos > MAX_PUNTOS) {
                                System.out.println("Ingrese los puntos del registro " + r + ": ");
                                puntos = sc.nextFloat();

                                if (puntos < MIN_PUNTOS || puntos > MAX_PUNTOS) {
                                    rechazados_grup++;
                                    System.out.println("Dato inválido: ingrese de nuevo.");
                                }
                            }
                            total_grup = total_grup + puntos;

                            if (r == 1) {
                                max_grup = puntos;
                                min_grup = puntos;
                            }
                            if (puntos > max_grup) {
                                max_grup = puntos;
                            } else if (puntos < min_grup) {
                                min_grup = puntos;
                            }

                            if (puntos >= nota_min) {
                                aprobados_grup++;
                                if (puntos >= EXCELENTE) {
                                    excelentes_grup++;
                                }
                            }
                        }

                        promedio = (float) total_grup / REGISTROS;
                        total_gen = total_gen + total_grup;
                        rechazados_gen = rechazados_gen + rechazados_grup;
                        aprobados_gen = aprobados_gen + aprobados_grup;
                        excelentes_gen = excelentes_gen + excelentes_grup;

                        if (total_grup > mayor) {
                            mayor = total_grup;
                            grupo_mayor = c;
                        }
                        if (total_grup < menor) {
                            menor = total_grup;
                            grupo_menor = c;
                        }

                        if (promedio < nota_min) {
                            categoria_grup = 1;
                        } else if (promedio < EXCELENTE) {
                            categoria_grup = 2;
                        } else {
                            categoria_grup = 3;
                        }

                        if (c == 1) {
                            max_gen = max_grup;
                            min_gen = min_grup;
                        }
                        if (max_grup > max_gen) {
                            max_gen = max_grup;
                        }
                        if (min_grup < min_gen) {
                            min_gen = min_grup;
                        }

                        System.out.println("\nINFORME PARCIAL GRUPO " + c);
                        System.out.println("Nota mínima de aprobación: " + nota_min);
                        System.out.println("Total de puntos: " + total_grup);
                        System.out.println("Promedio: " + promedio);
                        System.out.println("Máximo: " + max_grup);
                        System.out.println("Mínimo: " + min_grup);
                        System.out.println("Rechazados: " + rechazados_grup);
                        System.out.println("Aprobados: " + aprobados_grup);
                        System.out.println("Excelentes: " + excelentes_grup);

                        switch (categoria_grup) {
                            case 1:
                                System.out.println("Categoría: Por debajo de la nota mínima. ");
                                break;
                            case 2:
                                System.out.println("Categoría: Aprobado. ");
                                break;
                            case 3:
                                System.out.println("Categoría: Excelente. ");
                                break;
                        }
                    }
                    break;

                case 2:
                    if (total_reg > 0) {
                        promedio = (float) total_gen / total_reg;
                        rechazados_p = rechazados_gen * 100.0f / (total_reg + rechazados_gen);
                        aprobados_p = aprobados_gen * 100.0f / total_reg;
                        excelentes_p = excelentes_gen * 100.0f / total_reg;

                        System.out.println("\nINFORME GENERAL ");
                        System.out.println("Registros válidos: " + total_reg);
                        System.out.println("Registros rechazados: " + rechazados_gen);
                        System.out.println("Porcentaje de rechazados: " + rechazados_p);
                        System.out.println("Total de puntos: " + total_gen);
                        System.out.println("Promedio general: " + promedio);
                        System.out.println("Máximo: " + max_gen);
                        System.out.println("Mínimo: " + min_gen);
                        System.out.println("Aprobados: " + aprobados_gen + " (" + aprobados_p + "%)");
                        System.out.println("Excelentes: " + excelentes_gen + " (" + excelentes_p + "%)");

                        if (promedio < NOTA_MENOR) {
                            System.out.println("Resultado general: Proceso de aprendizaje por mejorar.");
                        } else {
                            System.out.println("Resultado general: Proceso de aprendizaje adecuado.");
                        }

                        if (cant_grup > 1) {
                            System.out.println("Comparación entre grupos: ");
                            System.out.println("Grupo con más puntos: " + grupo_mayor);
                            System.out.println("Grupo con menos puntos: " + grupo_menor);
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
