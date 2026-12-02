import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
         mostrarMenu();
    }

    public static void mostrarMenu() {
        Scanner mgg = new Scanner(System.in);
        int opcion = 0;
        int tamanio = 0;
        int[] notas = new int[50];
        int nota = 0;
        boolean cerrar = false;
        do {
            System.out.println("============================");
            System.out.println("      Gestion de notas      ");
            System.out.println("============================");
            System.out.println("1. Registrar notas");
            System.out.println("2. Mostrar suspensos y todas las notas");
            System.out.println("3. Buscar una nota");
            System.out.println("4. Ordenar las notas");
            System.out.println("5. Buscar una ota mediante otro algoritmo");
            System.out.println("6. Analizar una palabra");
            System.out.println("7. Salir");
            System.out.println("============================");
            System.out.print("Eliga opcion: ");
            opcion = mgg.nextInt();

            switch (opcion) {

                case 1: {

                    System.out.println("Ha seleccionado registrar notas");
                    System.out.println("¿Cuantas notas desea registrar?:");
                    tamanio = mgg.nextInt();
                    for (int i = 0; i < tamanio; i++) {
                        System.out.println("Introduzca nota");
                        notas[i] = mgg.nextInt();
                    }
                    break;
                }
                case 2: {
                    System.out.println("Ha seleccionado mostrar suspensos y todas las notas");
                    for (int i = 0; i < tamanio; i++) {
                        if (nota < 5) {
                            System.out.println("Posicion: " + i + ": " + notas[i] + " Suspenso");
                        } else {
                            System.out.println("Posicion: " + i + ": " + notas[i] + " Aprobado");
                        }
                    }
                    break;
                }
                case 3: {
                    System.out.println("Ha seleccionado buscar una nota");
                    System.out.println("Introduzca nota :");
                    nota=mgg.nextInt();
                    notas = new int[tamanio];
                    for (int i = 0; i < tamanio || cerrar; i++) {
                        if (nota == notas[i]) {
                            System.out.println("Aparece en la posicion: " + i);
                            cerrar = true;

                        }
                        if (cerrar == false) {
                            System.out.println("No existe");
                        }
                    }
                    break;
                }
                case 4: {
                    System.out.println("Ha seleccionado ordenar las notas");
                    break;
                }
                case 5: {
                    System.out.println("Ha seleccionado buscar una ota mediante otro algoritmo");
                    break;
                }
                case 6: {
                    System.out.println("Ha seleccionado analizar una palabra");
                    break;
                }
                case 7: {
                    System.out.println("Saliendo de la tercera práctica. Muchas gracias");
                    break;
                }
                default: {
                    System.out.println("Introduzca un número válido");
                }

            }
        } while (opcion != 7);
    }
    /*public static boolean estaSuspenso(int nota) {
        int nota = 0;
        if (nota < 5) {
            System.out.println("Posicion: " + i + ": " + notas[i] + " Suspenso");
            return false;
        } else {
            System.out.println("Posicion: " + i + ": " + notas[i] + " Aprobado");
            return true;
        }
    }*/
}