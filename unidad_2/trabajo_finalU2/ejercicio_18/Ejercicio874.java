import java.util.Scanner;

public class Ejercicio874 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN_SALDO = 0;
        int MAX_SALDO = 10000;
        int MAX_GRUPOS = 3;
        int REQUERIDO_1 = 500; 
        int REQUERIDO_2 = 1000; 
        int REQUERIDO_3 = 2000; 
        int PREFERENCIAL = 8000; 
        int opcion = 0, cantidad_grupos = 0, total_registros = 0, saldo = 0, saldo_requerido = 0, grupo_mejor = 0, grupo_peor = 0;
        int total_grupo = 0, rechazados_grupo = 0, maximo_grupo = 0, minimo_grupo = 0; 
        int cumplen_grupo = 0, sin_fondos_grupo = 0, preferenciales_grupo = 0; 
        int total_general = 0, rechazados_general = 0, maximo_general = 0, minimo_general = 0; 
        int cumplen_general = 0, sin_fondos_general = 0, preferenciales_general = 0; 
        float promedio_grupo = 0.0f, promedio_general = 0.0f, mejor_promedio = 0.0f, peor_promedio = 0.0f; 
        float porc_rechazados = 0.0f, porc_cumplen = 0.0f, porc_sin_fondos = 0.0f, porc_preferenciales = 0.0f;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\nSISTEMA BANCARIO");
            System.out.println("Opción 1: Empezar ejecución");
            System.out.println("Opción 2: Consultar informe general");
            System.out.println("Opción 3: Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    total_general = 0;
                    rechazados_general = 0;
                    cumplen_general = 0;
                    sin_fondos_general = 0;
                    preferenciales_general = 0;
                    mejor_promedio = -1;
                    peor_promedio = MAX_SALDO + 1;
                    cantidad_grupos = 0;

                    while (cantidad_grupos < 1 || cantidad_grupos > MAX_GRUPOS) {
                        System.out.println("\nIngrese la cantidad de grupos (de 1 a 3): ");
                        cantidad_grupos = sc.nextInt();

                        if (cantidad_grupos < 1 || cantidad_grupos > MAX_GRUPOS) {
                            System.out.println("Error: intente de nuevo.");
                        }
                    }
                    total_registros = cantidad_grupos * REGISTROS;

                    for (int c = 1; c <= cantidad_grupos; c++) {
                        System.out.println(" \nGrupo " + c + ": ");

                        total_grupo = 0;
                        rechazados_grupo = 0;
                        cumplen_grupo = 0;
                        sin_fondos_grupo = 0;
                        preferenciales_grupo = 0;

                        if (c == 1) {
                            saldo_requerido = REQUERIDO_1;
                        } else if (c == 2) {
                            saldo_requerido = REQUERIDO_2;
                        } else {
                            saldo_requerido = REQUERIDO_3;
                        }

                        for (int r = 1; r <= REGISTROS; r++) {
                            saldo = -1;

                            while (saldo < MIN_SALDO || saldo > MAX_SALDO) {
                                System.out.println("Ingrese el saldo del registro " + r + ": ");
                                saldo = sc.nextInt();

                                if (saldo < MIN_SALDO || saldo > MAX_SALDO) {
                                    rechazados_grupo++;
                                    System.out.println("Dato inválido: ingrese de nuevo.");
                                }
                            }
                            total_grupo = total_grupo + saldo;

                            if (r == 1) {
                                maximo_grupo = saldo;
                                minimo_grupo = saldo;
                            }
                            if (saldo > maximo_grupo) {
                                maximo_grupo = saldo;
                            } else if (saldo < minimo_grupo) {
                                minimo_grupo = saldo;
                            }

                            if (saldo >= saldo_requerido) {
                                cumplen_grupo++;
                                if (saldo >= PREFERENCIAL) {
                                    preferenciales_grupo++;
                                    System.out.println("Categoría del cliente: Preferencial. ");
                                } else {
                                    System.out.println("Categoría del cliente: Estándar. ");
                                }
                            } else {
                                if (saldo == 0) {
                                    sin_fondos_grupo++;
                                    System.out.println("Categoría del cliente: Sin fondos. ");
                                } else {
                                    System.out.println("Categoría del cliente: Saldo insuficiente. ");
                                }
                            }
                        }

                        promedio_grupo = (float) total_grupo / REGISTROS;
                        total_general = total_general + total_grupo;
                        rechazados_general = rechazados_general + rechazados_grupo;
                        cumplen_general = cumplen_general + cumplen_grupo;
                        sin_fondos_general = sin_fondos_general + sin_fondos_grupo;
                        preferenciales_general = preferenciales_general + preferenciales_grupo;

                        if (promedio_grupo > mejor_promedio) {
                            mejor_promedio = promedio_grupo; 
                            grupo_mejor = c;
                        }
                        if (promedio_grupo < peor_promedio) {
                            peor_promedio = promedio_grupo;
                            grupo_peor = c;
                        }

                        if (c == 1) {
                            maximo_general = maximo_grupo;
                            minimo_general = minimo_grupo;
                        }
                        if (maximo_grupo > maximo_general) {
                            maximo_general = maximo_grupo;
                        }
                        if (minimo_grupo < minimo_general) {
                            minimo_general = minimo_grupo;
                        }

                        System.out.println("\nINFORME PARCIAL GRUPO " + c);
                        System.out.println("Saldo requerido: $" + saldo_requerido);
                        System.out.println("Total de saldos: $" + total_grupo);
                        System.out.println("Promedio: $" + promedio_grupo);
                        System.out.println("Máximo: $" + maximo_grupo);
                        System.out.println("Mínimo: $" + minimo_grupo);
                        System.out.println("Rechazados: " + rechazados_grupo);
                        System.out.println("Cumplen el saldo requerido: " + cumplen_grupo);
                        System.out.println("Clientes preferenciales: " + preferenciales_grupo);
                        System.out.println("Cuentas sin fondos: " + sin_fondos_grupo);

                        if (promedio_grupo < saldo_requerido) {
                            System.out.println("Categoría: Cartera en riesgo. ");
                        } else if (promedio_grupo < saldo_requerido * 3.0) {
                            System.out.println("Categoría: Cartera estable. ");
                        } else {
                            System.out.println("Categoría: Cartera sólida. ");
                        }
                    }
                    break;

                case 2:
                    if (total_registros > 0) {
                        promedio_general = (float) total_general / total_registros;
                        porc_rechazados = rechazados_general * 100.0f / (total_registros + rechazados_general);
                        porc_cumplen = cumplen_general * 100.0f / total_registros;
                        porc_sin_fondos = sin_fondos_general * 100.0f / total_registros;
                        porc_preferenciales = preferenciales_general * 100.0f / total_registros;

                        System.out.println("\nINFORME GENERAL ");
                        System.out.println("Registros válidos: " + total_registros);
                        System.out.println("Registros rechazados: " + rechazados_general);
                        System.out.println("Porcentaje de rechazados: " + porc_rechazados);
                        System.out.println("Total de saldos: $" + total_general);
                        System.out.println("Promedio general: $" + promedio_general);
                        System.out.println("Máximo: $" + maximo_general);
                        System.out.println("Mínimo: $" + minimo_general);
                        System.out.println("Cumplen el saldo requerido: " + cumplen_general + " (" + porc_cumplen + "%)"); 
                        System.out.println("Clientes preferenciales: " + preferenciales_general + " (" + porc_preferenciales + "%)");
                        System.out.println("Cuentas sin fondos: " + sin_fondos_general + " (" + porc_sin_fondos + "%)");

                        if (porc_cumplen < 50) {
                            System.out.println("Categoría general: Cartera general en riesgo. ");
                        } else {
                            System.out.println("Categoría general: Cartera general estable. ");
                        }

                        if (cantidad_grupos > 1) {
                            System.out.println("Comparación entre grupos: ");
                            System.out.println("Grupo con mayor promedio: " + grupo_mejor + ", con promedio de " + mejor_promedio);
                            System.out.println("Grupo con menor promedio: " + grupo_peor + ", con promedio de " + peor_promedio);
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