import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int opcion = 0;
        int tamanio = 0;
        int[] notas = new int[0];
        Scanner mgg = new Scanner(System.in);

        do {
            mostrarMenu();
            opcion = mgg.nextInt();
            switch (opcion) {

                case 1: {
                    System.out.println("Ha seleccionado pedir tamaño array e insertarlo en array");
                    System.out.println("¿Cuantas notas desea registrar?:");
                    tamanio = mgg.nextInt();
                    notas = new int [tamanio];
                    for (int i = 0; i < tamanio; i++) {
                        System.out.println("Introduzca nota");
                        notas[i] = mgg.nextInt();
                    }
                    break;
                }
                case 2: {
                    System.out.println("Ha seleccionado mostrar array");
                    for (int i = 0; i < tamanio; i++) {
                        System.out.println(notas[i]);
                    }
                    break;
                }
                case 3: {
                    System.out.println("Ha seleccionado salir");
                    break;
                }
                default: {
                    System.out.println("Vuelva a introducir un numero correcto");
                }
            }

        }while(opcion!=3);
    }
    public static void mostrarMenu(){

            System.out.println("---------------------");
            System.out.println("Menu de Mario");
            System.out.println("---------------------");
            System.out.println("1. Pedir tamaño array y ponerlo en un array");
            System.out.println("2. Mostrar array");
            System.out.println("3. Salir");
            System.out.println("---------------------");
            System.out.print("Seleccione una opcion: ");
    }
}