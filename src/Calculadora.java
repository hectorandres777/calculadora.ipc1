import java.util.Scanner;

public static void main(String[] args) {

    System.out.println("***Calculadora***");

    var colsola = new Scanner(System.in);

    System.out.print("\ningresa un numero: ");
    double valor1 = Double.parseDouble(colsola.nextLine());
    System.out.print("ingresa otro numero: ");
    double valor2 = Double.parseDouble(colsola.nextLine());

    int opcion;
    do {
        System.out.println("opciones de la calculadora:");
        System.out.println("1. suma");
        System.out.println("2. resta");
        System.out.println("3. Multiplicacion");
        System.out.println("4. Division");
        System.out.println("5. Pontencia");
        System.out.println("6. Raiz");
        System.out.println("7. salir");
        System.out.println("Seleccione una opcion: ");
        opcion = colsola.nextInt();

        if (opcion >= 1 && opcion <= 6) {

            switch (opcion) {
                case 1:
                    System.out.println("resultado " + (valor1 + valor2));
                    break;
                case 2:
                    System.out.println("resultado " + (valor1 - valor2));
                    break;
                case 3:
                    System.out.println("resultado " + (valor1 * valor2));
                    break;
                case 4:
                    if (valor2 != 0) {
                        System.out.println("resultado  " + (valor1 / valor2));
                    } else {
                        System.out.println("error: no se puede dividir en 0");
                    }
                    break;
                case 5:
                    System.out.println("resultado " + Math.pow(valor1, valor2));
                    break;
                case 6:
                    if (valor1 >= 0 && valor2 >= 0) {
                        System.out.println("raiz del primer numero: " + Math.sqrt(valor1));
                        System.out.println("raiz del segundo numero: " + Math.sqrt(valor2));
                    } else {
                        System.out.println("error: no se puede calcular raiz de valores menoque que 0");
                    }
                    break;

            }
        } else if (opcion != 7) {
            System.out.println("opcion invalida");
        }

    } while (opcion != 7);
    System.out.println("gracias por usar la calculadora");

}