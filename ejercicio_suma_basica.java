import java.util.Scanner;

class ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int modulo1 = 0;
        int modulo2 = 0;
        int modulo3 = 0;
        int media = 0;
        int opcion=0;
        double mediaFinal=0;

        while (opcion !=3) {
            System.out.println("Menu de opciones:");
            System.out.println("1. Ingresar notas");
            System.out.println("2. Calcular media");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.println("Ingrese las notas de los módulos.");

                while (modulo1 < 1 || modulo1 > 10) {
                    System.out.print("Ingrese la nota del módulo 1 (entre 1 y 10): ");
                    modulo1 = sc.nextInt();
                    if (modulo1 < 1 || modulo1 > 10) {
                        System.out.println("Nota inválida. Por favor, intente de nuevo.");
                        System.out.println("tu nota en el modulo 1 es: " + modulo1);
                    }
                }
                while (modulo2 < 1 || modulo2 > 10) {
                    System.out.print("Ingrese una nota entre 1 y 10: ");
                    modulo2 = sc.nextInt();
                    if (modulo2 < 1 || modulo2 > 10) {
                        System.out.println("Nota inválida. Por favor, intente de nuevo.");
                        System.out.println("tu nota en el modulo 2 es: " + modulo2);
                    }
                }
                while (modulo3 < 1 || modulo3 > 10) {
                    System.out.print("Ingrese una nota entre 1 y 10: ");
                    modulo3 = sc.nextInt();
                    if (modulo3 < 1 || modulo3 > 10) {
                        System.out.println("Nota inválida. Por favor, intente de nuevo.");
                        System.out.println("tu nota en el modulo 3 es: " + modulo3);
                    }
                }

            } else if (opcion == 2) {
                System.out.println("Calculando la media de las notas.");
                media = (modulo1 + modulo2 + modulo3) / 3;
                System.out.println("La media de las notas es: " + media);
                if (media < 5) {
                    System.out.println(" no superado");
                } else if (media >= 5 && media < 7) {
                    System.out.println(" aprobado");
                } else if (media >= 7 && media < 9) {
                    System.out.println(" notable");
                } else {
                    System.out.println(" sobresaliente");
                }
            } else if (opcion == 3) {
                System.out.println("Saliendo del programa.");
            } else {
                    System.out.println("fin del programa");
            }
            } sc.close();
        }
    }
