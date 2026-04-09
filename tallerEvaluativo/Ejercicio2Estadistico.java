package tallerEvaluativo;

/*
 * EJERCICIO 2 – N NÚMEROS (Análisis Estadístico) usando Vectores/Arreglos
 * =========================================================================
 * Lee N números (N >= 50) y un entero K (2 <= K <= 20).
 * Realiza análisis estadístico completo con arreglos obligatorios,
 * búsqueda secuencial, ordenamiento burbuja y búsqueda binaria.
 */

import java.util.Scanner;

public class Ejercicio2Estadistico {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int n;

        // ! Pedimos N (mínimo 50)

        do {
            System.out.print("Cuantos numeros va a ingresar (minimo 50): ");
            n = Integer.parseInt(leer.nextLine());
        } while (n < 50);

        // ! Pedimos K (entre 2 y 20)

        int k;
        do {
            System.out.print("Digite el valor de K (entre 2 y 20): ");
            k = Integer.parseInt(leer.nextLine());
        } while (k < 2 || k > 20);

        // ! Declaración de vectores obligatorios

        double num[] = new double[n];
        boolean esEntero[] = new boolean[n];
        boolean esMult5[] = new boolean[n];
        boolean esMultK[] = new boolean[n];
        boolean esPositivo[] = new boolean[n];
        int clasRango[] = new int[n]; // 1..5
        int id[] = new int[n];

        // !  Variables auxiliares

        int contadorMult5 = 0;
        double sumaNoMult5 = 0;
        double sumaTotal = 0;
        int positivos = 0;

        // ! Lectura de números
        
        for (int i = 0; i < n; i++) {

            System.out.print("Digite numero " + (i + 1) + ": ");
            num[i] = Double.parseDouble(leer.nextLine());

            id[i] = i + 1; // vector de los id clave 

            //!  Verificar si es entero

            if (num[i] == (int) num[i]) {
                esEntero[i] = true;
            } else {
                esEntero[i] = false;
            }

            //!  Verificar si es positivo

            if (num[i] > 0) {
                esPositivo[i] = true;
                positivos++;
            } else {
                esPositivo[i] = false;
            }

            //!   Solo si es entero revisamos múltiplos

            if (esEntero[i]) {

                if ((int) num[i] % 5 == 0) {
                    esMult5[i] = true;
                    contadorMult5++;
                } else {
                    esMult5[i] = false;
                }

                if ((int) num[i] % k == 0) {
                    esMultK[i] = true;
                } else {
                    esMultK[i] = false;
                }

            } else {
                esMult5[i] = false;
                esMultK[i] = false;
            }

            // ! Sumar los que NO son múltiplos de 5

            if (!esMult5[i]) {
                sumaNoMult5 += num[i];
            }

            // ! Suma total

            sumaTotal += num[i];

            // ! Clasificación por rango simple

            if (num[i] < 0)
                clasRango[i] = 1;
            else if (num[i] <= 100)
                clasRango[i] = 2;
            else if (num[i] <= 500)
                clasRango[i] = 3;
            else if (num[i] <= 1000)
                clasRango[i] = 4;
            else
                clasRango[i] = 5;
        }

        // ! Vector auxiliar para múltiplos de 5

        double multiplos5[] = new double[contadorMult5];
        int pos = 0;

        for (int i = 0; i < n; i++) {
            if (esMult5[i]) {
                multiplos5[pos] = num[i];
                pos++;
            }
        }

        // !Mostrar múltiplos de 5

        System.out.println("\nMultiplos de 5:");
        for (int i = 0; i < multiplos5.length; i++) {
            System.out.println(multiplos5[i]);
        }

        // ! Promedio general

        double promedio = sumaTotal / n;

        // ! Porcentaje de positivos

        double porcentajePositivos = (positivos * 100.0) / n;

        // ! Mayor, menor y repeticiones

        double mayor = num[0];
        double menor = num[0];
        int vecesMayor = 0;
        int vecesMenor = 0;

        for (int i = 0; i < n; i++) {
            if (num[i] > mayor) {
                mayor = num[i];
            }
            if (num[i] < menor) {
                menor = num[i];
            }
        }

        for (int i = 0; i < n; i++) {
            if (num[i] == mayor)
                vecesMayor++;
            if (num[i] == menor)
                vecesMenor++;
        }

        // ! Segundo mayor distinto

        double segundoMayor = Double.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (num[i] > segundoMayor && num[i] < mayor) {
                segundoMayor = num[i];
            }
        }

        // ! RESULTADOS

        System.out.println("\nSuma de los NO multiplos de 5: " + sumaNoMult5);
        System.out.println("Promedio general: " + promedio);
        System.out.println("Porcentaje de positivos: " + porcentajePositivos + "%");
        System.out.println("Mayor: " + mayor + " aparece " + vecesMayor + " veces");
        System.out.println("Menor: " + menor + " aparece " + vecesMenor + " veces");
        System.out.println("Segundo mayor distinto: " + segundoMayor);

        // ! BUSQUEDA SECUENCIAL POR ID

        System.out.print("\nDigite un ID para buscar (secuencial): ");
        int buscar = Integer.parseInt(leer.nextLine());

        boolean encontrado = false;

        for (int i = 0; i < n; i++) {
            if (id[i] == buscar) {
                System.out.println("Encontrado: Numero = " + num[i]);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontro el ID");
        }

    }
}