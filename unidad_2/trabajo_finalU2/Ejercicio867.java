import java.util.Scanner;

public class Ejercicio867 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN_HORAS = 0;
        int MAX_HORAS = 240;
        int MAX_GRUPOS = 3;
        int NORMAL = 160;
        int CRITICO = 230;
        int opcion = 0, horas = 0, num_grupos = 0, t_registros = 0;
        int mayor_t = 0, menor_t = 0, grupo_mayor = 0, grupo_menor = 0;
        int t_grupo = 0, r_grupo = 0, c_grupo = 0, max_grupo = 0, min_grupo = 0;
        int t_general = 0, r_general = 0, c_general = 0, max_general = 0, min_general = 0;
        float promedio = 0.0f, p_rechazados = 0.0f;
        Scanner sc = new Scanner(System.in);

        do {
        System.out.println("\nSISTEMA DE CONTROL DE ASISTENCIAS");
        System.out.println("Opción 1: Nueva ejecución");
        System.out.println("Opción 2: Consultar informe general");
        System.out.println("Opción 3: Salir");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                t_general = 0;
                r_general = 0;
                mayor_t = -1;
                menor_t = REGISTROS * MAX_HORAS + 1;
                num_grupos = 0;

                while (num_grupos < 1 || num_grupos > MAX_GRUPOS) {
                System.out.println("\nIngrese la cantidad de grupos (de 1 a 3): ");
                num_grupos = sc.nextInt();
            
                if (num_grupos < 1 || num_grupos > MAX_GRUPOS) {
                    System.out.println("Error: ingrese la cantidad correcta.");
                }
            }
            t_registros = num_grupos * REGISTROS;
        
            for (int n = 1; n <= num_grupos; n++) {
                System.out.println(" \nGrupo " + n + ": ");

                t_grupo = 0;
                r_grupo = 0;
                c_grupo = 0;
                
                for (int r = 1; r <= REGISTROS; r++) {
                    horas = -1;
                    
                    while (horas < MIN_HORAS || horas > MAX_HORAS) {
                        System.out.println("Ingrese las horas del registro " + r + " (de 0 a 240): ");
                        horas = sc.nextInt();
                        
                        if (horas < MIN_HORAS || horas > MAX_HORAS) {
                            r_grupo++;
                            System.out.println("Dato inválido: intente de nuevo.");
                        }
                    }
                    t_grupo = t_grupo + horas;

                    if (r == 1) {
                        max_grupo = horas;
                        min_grupo = horas;
                    }
                    if (horas > max_grupo) {
                        max_grupo = horas;
                    } else if (horas < min_grupo) {
                        min_grupo = horas;
                    }
                }

                promedio = (float) t_grupo / REGISTROS;
                t_general = t_general + t_grupo;
                r_general = r_general + r_grupo;

                if (t_grupo > mayor_t) {
                    mayor_t = t_grupo;
                    grupo_mayor = n;
                } 
                if (t_grupo < menor_t) {
                    menor_t = t_grupo;
                    grupo_menor = n;    
                }

                if (promedio < NORMAL) {
                    c_grupo = 1;
                } else if (promedio < CRITICO) {
                    c_grupo = 2;
                } else {
                    c_grupo = 3;
                }

                if (n == 1) {
                    max_general = max_grupo;
                    min_general = min_grupo;
                }
                if (max_grupo > max_general) {
                    max_general = max_grupo; 
                }
                if (min_grupo < min_general) {
                    min_general = min_grupo; 
                }

                System.out.println("\nINFORME PARCIAL GRUPO " + n);
                System.out.println("Total de horas: " + t_grupo);
                System.out.println("Promedio: " + promedio);
                System.out.println("Máximo: " + max_grupo);
                System.out.println("Mínimo: " + min_grupo);
                System.out.println("Rechazados: " + r_grupo);

                switch (c_grupo) {
                    case 1:
                        System.out.println("Categoría: Baja ");
                        break;
                    case 2:
                        System.out.println("Categoría: Normal ");    
                        break;
                    case 3:
                        System.out.println("Categoría: Crítica ");    
                        break;
                }
            }
                break;

            case 2:
                if (t_registros > 0) { 
                    promedio = (float) t_general / t_registros;
                    
                    if (promedio < NORMAL) {
                        c_general = 1;
                    } else if (promedio < CRITICO) {
                        c_general = 2;
                    } else {
                        c_general = 3;
                    }
                    
                    p_rechazados = r_general * 100.0f / (t_registros + r_general);

                    System.out.println("\nINFORME GENERAL ");
                    System.out.println("Registros válidos: " + t_registros);
                    System.out.println("Registros rechazados: " + r_general);
                    System.out.println("Porcentaje de rechazados: " + p_rechazados);
                    System.out.println("Total de horas: " + t_general);
                    System.out.println("Promedio general: " + promedio);
                    System.out.println("Máximo: " + max_general);
                    System.out.println("Mínimo: " + min_general);

                    switch (c_general) {
                        case 1:
                            System.out.println("Categoría general: Baja ");
                            break;
                        case 2:
                            System.out.println("Categoría general: Normal ");    
                            break;
                        case 3:
                            System.out.println("Categoría general: Crítica ");    
                            break;
                        }

                        if (num_grupos > 1) {
                            System.out.println("Comparación entre grupos: ");
                            System.out.println("Grupo con más horas: " + grupo_mayor);
                            System.out.println("Grupo con menos horas: " + grupo_menor);   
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
