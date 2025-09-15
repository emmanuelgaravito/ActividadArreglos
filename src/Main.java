import java.util.Scanner;

/*
Pseudocódigo:

Definir arr1[7], arr2[7], diferencia[7]

Para i de 0 a 6 hacer
    Leer arr1[i]

Para i de 0 a 6 hacer
    Leer arr2[i]

Para i de 0 a 6 hacer
    diferencia[i] ← arr1[i] - arr2[i]

Mostrar todos los valores de diferencia

promedio ← suma(diferencia) / 7
Mostrar promedio
*/

public class Main {

    public static void main(String[] args) {
        calcularDiferencias();
        // multidimensionalArray();
    }

    public static void calcularDiferencias() {
        Scanner scanner = new Scanner(System.in);

        int[] arr1 = new int[7];
        int[] arr2 = new int[7];
        int[] differenceArray = new int[7];
        int suma = 0;


        for (int i = 0; i < arr1.length; i++) {
            System.out.print("Ingrese el valor del primer arreglo en la posición " + i + ": ");
            arr1[i] = scanner.nextInt();
        }


        for (int i = 0; i < arr2.length; i++) {
            System.out.print("Ingrese el valor del segundo arreglo en la posición " + i + ": ");
            arr2[i] = scanner.nextInt();
        }


        for (int i = 0; i < differenceArray.length; i++) {
            differenceArray[i] = arr1[i] - arr2[i];
            suma += differenceArray[i];
        }


        System.out.println("\nValores del arreglo de diferencias:");
        for (int i = 0; i < differenceArray.length; i++) {
            System.out.println("Posición " + i + ": " + differenceArray[i]);
        }

        // Calcular y mostrar promedio
        double promedio = (double) suma / differenceArray.length;
        System.out.println("\nEl promedio del arreglo de diferencias es: " + promedio);
    }
    /*
       Haciendo lo mismo pero con un array de dos dimesiones:

       public static void multidimensionalArray() {
        Scanner scanner = new Scanner(System.in);
        int[][] multiArray = new int[2][7];
        int[] differenceArray = new int[7];
        int counter = 0;


        for (int i = 0; i < multiArray.length; i++) {
            for (int j = 0; j < multiArray[i].length; j++) {
                System.out.print("Ingrese el valor del array en la posicion" + i + "x" + j + ": ");
                multiArray[i][j] = scanner.nextInt();
                if(i == multiArray.length-1){
                    differenceArray[j] = multiArray[i-1][j]-multiArray[i][j];
                    System.out.println("El valor del array de diferencias en la posicion " + j + " es: "+ differenceArray[j]);
                    counter += differenceArray[j];
                    System.out.println(counter);
                }
            }
        }
        double average = (double) counter / differenceArray.length;
        System.out.println("El promedio del array de diferencias es: " + average);
    }*/
}