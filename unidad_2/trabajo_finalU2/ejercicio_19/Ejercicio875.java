import java.util.Scanner;

public class Ejercicio875 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN_PROD = 10;
        int MAX_PROD = 2000;
        int MAX_GRUPOS = 3;
        int CUOTA_1 = 300;
        int CUOTA_2 = 500;
        int CUOTA_3 = 800;
        int EFIC_BAJA = 70;
        int EFIC_META = 100;
        int opcion = 0, cant_grupos = 0, total_reg = 0, cuota = 0, producido = 0, turno_top = 0, turno_bajo = 0;
        int suma_turno = 0, rechazos_turno = 0, maximo_turno = 0, minimo_turno = 0;
        int cumplen_turno = 0, excepcionales_turno = 0, criticos_turno = 0, excedente_turno = 0, faltante_turno = 0;
        int suma_planta = 0, rechazos_planta = 0, maximo_planta = 0, minimo_planta = 0, cuota_planta = 0;
        int cumplen_planta = 0, excepcionales_planta = 0, criticos_planta = 0;
        int excedente_planta = 0, faltante_planta = 0;
        float promedio_planta = 0.0f, eficiencia_planta = 0.0f, efic_top = 0.0f, efic_bajo = 0.0f;
        float porc_rechazos = 0.0f, porc_cumplen = 0.0f, porc_excepcionales = 0.0f, porc_criticos = 0.0f, promedio_turno = 0.0f, eficiencia_turno = 0.0f;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\nSISTEMA DE CONTROL DE PRODUCCIÓN");
            System.out.println("Opción 1: Iniciar ejecución");
            System.out.println("Opción 2: Consultar informe general");
            System.out.println("Opción 3: Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    suma_planta = 0;
                    rechazos_planta = 0;
                    cuota_planta = 0;
                    cumplen_planta = 0;
                    excepcionales_planta = 0;
                    criticos_planta = 0;
                    excedente_planta = 0;
                    faltante_planta = 0;
                    efic_top = -1;
                    efic_bajo = 1000;
                    cant_grupos = 0;

                    while (cant_grupos < 1 || cant_grupos > MAX_GRUPOS) {
                        System.out.println("\nIngrese la cantidad de grupos (de 1 a 3): ");
                        cant_grupos = sc.nextInt();

                        if (cant_grupos < 1 || cant_grupos > MAX_GRUPOS) {
                            System.out.println("Error: ingrese de nuevo.");
                        }
                    }
                    total_reg = cant_grupos * REGISTROS;

                    for (int c = 1; c <= cant_grupos; c++) {
                        System.out.println(" \nGrupo " + c + ": ");

                        suma_turno = 0;
                        rechazos_turno = 0;
                        cumplen_turno = 0;
                        excepcionales_turno = 0;
                        criticos_turno = 0;
                        excedente_turno = 0;
                        faltante_turno = 0;

                        if (c == 1) {
                            cuota = CUOTA_1;
                        } else if (c == 2) {
                            cuota = CUOTA_2;
                        } else {
                            cuota = CUOTA_3;
                        }

                        for (int r = 1; r <= REGISTROS; r++) {
                            producido = -1;

                            while (producido < MIN_PROD || producido > MAX_PROD) {
                                System.out.println("Ingrese la producción del registro " + r + ": ");
                                producido = sc.nextInt();

                                if (producido < MIN_PROD || producido > MAX_PROD) {
                                    rechazos_turno++;
                                    System.out.println("Dato inválido: ingrese de nuevo.");
                                }
                            }
                            suma_turno = suma_turno + producido;

                            if (r == 1) {
                                maximo_turno = producido;
                                minimo_turno = producido;
                            }
                            if (producido > maximo_turno) {
                                maximo_turno = producido;
                            } else if (producido < minimo_turno) {
                                minimo_turno = producido;
                            }

                            if (producido >= cuota) {
                                cumplen_turno++;
                                excedente_turno = excedente_turno + (producido - cuota);
                                if (producido >= cuota * 2) {
                                    excepcionales_turno++;
                                    System.out.println("Categoría del operario: Excepcional. ");
                                } else {
                                    System.out.println("Categoría del operario: Cumple la cuota. ");
                                }
                            } else {
                                faltante_turno = faltante_turno + (cuota - producido);
                                if (producido < cuota / 2) {
                                    criticos_turno++;
                                    System.out.println("Categoría del operario: Crítica. ");
                                } else {
                                    System.out.println("Categoría del operario: Por debajo de la cuota. ");
                                }
                            }
                        }

                        promedio_turno = (float) suma_turno / REGISTROS;
                        eficiencia_turno = suma_turno * 100.0f / (REGISTROS * cuota);
                        suma_planta = suma_planta + suma_turno;
                        rechazos_planta = rechazos_planta + rechazos_turno;
                        cuota_planta = cuota_planta + REGISTROS * cuota;
                        cumplen_planta = cumplen_planta + cumplen_turno;
                        excepcionales_planta = excepcionales_planta + excepcionales_turno;
                        criticos_planta = criticos_planta + criticos_turno;
                        excedente_planta = excedente_planta + excedente_turno;
                        faltante_planta = faltante_planta + faltante_turno;

                        if (eficiencia_turno > efic_top) {
                            efic_top = eficiencia_turno;
                            turno_top = c;
                        }
                        if (eficiencia_turno < efic_bajo) {
                            efic_bajo = eficiencia_turno;
                            turno_bajo = c;
                        }

                        if (c == 1) {
                            maximo_planta = maximo_turno;
                            minimo_planta = minimo_turno;
                        }
                        if (maximo_turno > maximo_planta) {
                            maximo_planta = maximo_turno;
                        }
                        if (minimo_turno < minimo_planta) {
                            minimo_planta = minimo_turno;
                        }

                        System.out.println("\nINFORME PARCIAL GRUPO " + c);
                        System.out.println("Cuota por operario: " + cuota);
                        System.out.println("Producción total: " + suma_turno);
                        System.out.println("Promedio de producción: " + promedio_turno);
                        System.out.println("Máximo: " + maximo_turno);
                        System.out.println("Mínimo: " + minimo_turno);
                        System.out.println("Rechazados: " + rechazos_turno);
                        System.out.println("Cumplen la cuota: " + cumplen_turno);
                        System.out.println("Producción excepcional: " + excepcionales_turno);
                        System.out.println("Producción crítica: " + criticos_turno);
                        System.out.println("Unidades de excedente: " + excedente_turno);
                        System.out.println("Unidades de faltante: " + faltante_turno);
                        System.out.println("Eficiencia del grupo: " + eficiencia_turno);

                        if (eficiencia_turno < EFIC_BAJA) {
                            System.out.println("Categoría: Producción deficiente. ");
                        } else if (eficiencia_turno < EFIC_META) {
                            System.out.println("Categoría: Producción aceptable. ");
                        } else {
                            System.out.println("Categoría: Producción óptima. ");
                        }
                    }
                    break;

                case 2:
                    if (total_reg > 0) {
                        promedio_planta = (float) suma_planta / total_reg;
                        eficiencia_planta = suma_planta * 100.0f / cuota_planta;
                        porc_rechazos = rechazos_planta * 100.0f / (total_reg + rechazos_planta);
                        porc_cumplen = cumplen_planta * 100.0f / total_reg;
                        porc_excepcionales = excepcionales_planta * 100.0f / total_reg;
                        porc_criticos = criticos_planta * 100.0f / total_reg;

                        System.out.println("\nINFORME GENERAL ");
                        System.out.println("Registros válidos: " + total_reg);
                        System.out.println("Registros rechazados: " + rechazos_planta);
                        System.out.println("Porcentaje de rechazados: " + porc_rechazos);
                        System.out.println("Producción total: " + suma_planta);
                        System.out.println("Promedio general: " + promedio_planta);
                        System.out.println("Máximo: " + maximo_planta);
                        System.out.println("Mínimo: " + minimo_planta);
                        System.out.println("Cumplen la cuota: " + cumplen_planta + " (" + porc_cumplen + "%)");
                        System.out.println("Producción excepcional: " + excepcionales_planta + " (" + porc_excepcionales + "%)");
                        System.out.println("Producción crítica: " + criticos_planta + " (" + porc_criticos + "%)");
                        System.out.println("Unidades de excedente: " + excedente_planta);
                        System.out.println("Unidades de faltante: " + faltante_planta);
                        System.out.println("Eficiencia general: " + eficiencia_planta);

                        if (eficiencia_planta < EFIC_META) {
                            System.out.println("Categoría general: Meta de producción no alcanzada. ");
                        } else {
                            System.out.println("Categoría general: Meta de producción alcanzada. ");
                        }

                        if (cant_grupos > 1) {
                            System.out.println("Comparación entre grupos: ");
                            System.out.println("Grupo más eficiente: " + turno_top + ", con eficiencia de " + efic_top);
                            System.out.println("Grupo menos eficiente: " + turno_bajo + ", con eficiencia de " + efic_bajo);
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