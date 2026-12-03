import java.util.Scanner;

public class Ejercicio876 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN_KM = 1;
        int MAX_KM = 500;
        int MAX_GRUPOS = 3;
        int PRES_1 = 50;
        int PRES_2 = 80;
        int PRES_3 = 120;
        int KM_ALERTA = 400;
        int USO_BAJO = 80;
        int USO_META = 100;
        int opcion = 0, cant_g = 0, total_registros = 0, km = 0, pres_registro = 0;
        int grupo_menor_uso = 0, grupo_mayor_uso = 0;
        int suma_km_grupo = 0, rechazos_grupo = 0, max_grupo = 0, min_grupo = 0, pres_grupo = 0;
        int largos_grupo = 0, sobrecostos_grupo = 0, alertas_grupo = 0;
        int suma_km_general = 0, rechazos_general = 0, max_general = 0, min_general = 0, pres_general = 0;
        int largos_general = 0, sobrecostos_general = 0, alertas_general = 0;
        float promedio_grupo = 0.0f, gasto_grupo = 0.0f, uso_grupo = 0.0f, costo_km = 0.0f, gasto_registro = 0.0f;
        float promedio_general = 0.0f, gasto_general = 0.0f, uso_general = 0.0f, uso_menor = 0.0f, uso_mayor = 0.0f;
        float porc_rechazos = 0.0f, porc_largos = 0.0f, porc_sobrecostos = 0.0f, porc_alertas = 0.0f;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\nSISTEMA DE TRANSPORTE");
            System.out.println("Opción 1: Iniciar ejecución");
            System.out.println("Opción 2: Consultar informe general");
            System.out.println("Opción 3: Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    suma_km_general = 0;
                    rechazos_general = 0;
                    pres_general = 0;
                    largos_general = 0;
                    sobrecostos_general = 0;
                    alertas_general = 0;
                    gasto_general = 0;
                    uso_menor = 10000;
                    uso_mayor = -1;
                    cant_g = 0;

                    while (cant_g < 1 || cant_g > MAX_GRUPOS) {
                        System.out.println("\nIngrese la cantidad de grupos (de 1 a 3): ");
                        cant_g = sc.nextInt();

                        if (cant_g < 1 || cant_g > MAX_GRUPOS) {
                            System.out.println("Error: intente de nuevo.");
                        }
                    }
                    total_registros = cant_g * REGISTROS;

                    for (int c = 1; c <= cant_g; c++) {
                        System.out.println(" \nGrupo " + c + ": ");

                        suma_km_grupo = 0;
                        rechazos_grupo = 0;
                        largos_grupo = 0;
                        sobrecostos_grupo = 0;
                        alertas_grupo = 0;
                        gasto_grupo = 0;

                        switch (c) {
                            case 1:
                                costo_km = 0.20f;
                                pres_registro = PRES_1;
                                break;
                            case 2:
                                costo_km = 0.35f;
                                pres_registro = PRES_2;
                                break;
                            default:
                                costo_km = 0.50f;
                                pres_registro = PRES_3;
                                break;
                        }

                        for (int r = 1; r <= REGISTROS; r++) {
                            km = -1;

                            while (km < MIN_KM || km > MAX_KM) {
                                System.out.println("Ingrese los kilómetros del registro " + r + ": ");
                                km = sc.nextInt();

                                if (km < MIN_KM || km > MAX_KM) {
                                    rechazos_grupo++;
                                    System.out.println("Dato inválido: ingrese de nuevo.");
                                }
                            }
                            suma_km_grupo = suma_km_grupo + km;
                            gasto_registro = km * costo_km;
                            gasto_grupo = gasto_grupo + gasto_registro;

                            if (r == 1) {
                                max_grupo = km;
                                min_grupo = km;
                            }
                            if (km > max_grupo) {
                                max_grupo = km;
                            } else if (km < min_grupo) {
                                min_grupo = km;
                            }

                            switch (km / 100) {
                                case 0:
                                    System.out.println("Tipo de viaje: Corto. ");
                                    break;
                                case 1:
                                case 2:
                                    System.out.println("Tipo de viaje: Medio. ");
                                    break;
                                case 3:
                                case 4:
                                    largos_grupo++;
                                    System.out.println("Tipo de viaje: Largo. ");
                                    break;
                                default:
                                    largos_grupo++;
                                    System.out.println("Tipo de viaje: Extremo. ");
                                    break;
                            }

                            if (gasto_registro > pres_registro) {
                                sobrecostos_grupo++;
                                if (km >= KM_ALERTA) {
                                    alertas_grupo++;
                                    System.out.println("Alerta: viaje largo con sobrecosto. ");
                                }
                            }
                        }

                        promedio_grupo = (float) suma_km_grupo / REGISTROS;
                        pres_grupo = REGISTROS * pres_registro;
                        uso_grupo = gasto_grupo * 100.0f / pres_grupo;
                        suma_km_general = suma_km_general + suma_km_grupo;
                        rechazos_general = rechazos_general + rechazos_grupo;
                        largos_general = largos_general + largos_grupo;
                        sobrecostos_general = sobrecostos_general + sobrecostos_grupo;
                        alertas_general = alertas_general + alertas_grupo;
                        gasto_general = gasto_general + gasto_grupo;
                        pres_general = pres_general + pres_grupo;

                        if (uso_grupo < uso_menor) {
                            uso_menor = uso_grupo;
                            grupo_menor_uso = c;
                        }
                        if (uso_grupo > uso_mayor) {
                            uso_mayor = uso_grupo;
                            grupo_mayor_uso = c;
                        }

                        if (c == 1) {
                            max_general = max_grupo;
                            min_general = min_grupo;
                        }
                        if (max_grupo > max_general) {
                            max_general = max_grupo;
                        }
                        if (min_grupo < min_general) {
                            min_general = min_grupo;
                        }

                        System.out.println("\nINFORME PARCIAL GRUPO " + c);
                        System.out.println("Costo por km: $" + costo_km);
                        System.out.println("Presupuesto por registro: $" + pres_registro);
                        System.out.println("Distancia total: " + suma_km_grupo + " km");
                        System.out.println("Promedio de distancia: " + promedio_grupo);
                        System.out.println("Máximo: " + max_grupo + " km");
                        System.out.println("Mínimo: " + min_grupo + " km");
                        System.out.println("Rechazados: " + rechazos_grupo);
                        System.out.println("Viajes largos: " + largos_grupo);
                        System.out.println("Viajes con sobrecosto: " + sobrecostos_grupo);
                        System.out.println("Alertas: " + alertas_grupo);
                        System.out.println("Gasto total: $" + gasto_grupo);
                        System.out.println("Presupuesto del grupo: $" + pres_grupo);
                        System.out.println("Uso del presupuesto: " + uso_grupo);

                        if (uso_grupo <= USO_META) {
                            if (uso_grupo <= USO_BAJO) {
                                System.out.println("Categoría: Dentro del presupuesto, con ahorro. ");
                            } else {
                                System.out.println("Categoría: Dentro del presupuesto. ");
                            }
                        } else {
                            System.out.println("Categoría: Presupuesto excedido. ");
                        }
                    }
                    break;

                case 2:
                    if (total_registros > 0) {
                        promedio_general = (float) suma_km_general / total_registros;
                        uso_general = gasto_general * 100.0f / pres_general;
                        porc_rechazos = rechazos_general * 100.0f / (total_registros + rechazos_general);
                        porc_largos = largos_general * 100.0f / total_registros;
                        porc_sobrecostos = sobrecostos_general * 100.0f / total_registros;
                        porc_alertas = alertas_general * 100.0f / total_registros;

                        System.out.println("\nINFORME GENERAL ");
                        System.out.println("Registros válidos: " + total_registros);
                        System.out.println("Registros rechazados: " + rechazos_general);
                        System.out.println("Porcentaje de rechazados: " + porc_rechazos);
                        System.out.println("Distancia total: " + suma_km_general + " km");
                        System.out.println("Promedio general: " + promedio_general);
                        System.out.println("Máximo: " + max_general + " km");
                        System.out.println("Mínimo: " + min_general + " km");
                        System.out.println("Viajes largos: " + largos_general + " (" + porc_largos + "%)");
                        System.out.println("Viajes con sobrecosto: " + sobrecostos_general + " (" + porc_sobrecostos + "%)");
                        System.out.println("Alertas: " + alertas_general + " (" + porc_alertas + "%)");
                        System.out.println("Gasto total: $" + gasto_general);
                        System.out.println("Presupuesto total: $" + pres_general);
                        System.out.println("Uso del presupuesto: " + uso_general);

                        if (uso_general < USO_BAJO) {
                            System.out.println("Categoría general: Operación de transporte eficiente. ");
                        } else if (uso_general < USO_META) {
                            System.out.println("Categoría general: Operación de transporte dentro del presupuesto. ");
                        } else {
                            System.out.println("Categoría general: Presupuesto de transporte excedido. ");
                        }

                        if (cant_g > 1) {
                            System.out.println("Comparación entre grupos:  ");
                            System.out.println("Grupo con menor uso del presupuesto: " + grupo_menor_uso + " (" + uso_menor + "%)");
                            System.out.println("Grupo con mayor uso del presupuesto: " + grupo_mayor_uso + " (" + uso_mayor + "%)");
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