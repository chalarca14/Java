// import java.util.Scanner;

// public class vectores {
//     public static void main(String[] args) {
//         // int[] num = new int[10];
//         // for (int i = 0; i < num.length; i++) {
//         // num[i] = i + 1;
//         // }
//         // for (int i = 0; i < num.length; i++) {
//         // System.out.println(num[i]);
//         // }

//         // numeros pares del 1 al 100
//         // *********************************************

//         // int [] pares = new int[50];
//         // for (int i = 0; i < pares.length; i++) {
//         // pares[i] = (i + 1) * 2;
//         // }
//         // for (int i = 0; i < pares.length; i++) {
//         // if (pares[i] % 2 == 0) {
//         // System.out.println(pares[i]);
//         // }
//         // }

//         // operacion entre vectores
//         // *******************************************************

//         // int[] vector1 = { 1, 2, 3, 4, 5 };
//         // int[] vector2 = { 5, 4, 3, 2, 1 };
//         // int[] resultado = new int[vector1.length];
//         // for (int i = 0; i < vector1.length; i++) {
//         // resultado[i] = vector1[i] + vector2[i];
//         // }
//         // for (int i = 0; i < resultado.length; i++) {
//         // System.out.println(resultado[i]);
//         // }

//         // lea un vector s de n elementos e inviertalo. muestre otro vector con el
//         // resultado
//         // *******************************************************
//         Scanner scanner = new Scanner(System.in);
//         int n = 0;
//         System.out.print("ingrese la mg del vector: ");
//         n = Integer.parseInt(scanner.nextLine());
//         int[] s = new int[n];
//         int[] resultado = new int[n];

//         for (int i = 0; i < s.length; i++) {
//             System.out.println("ingresa un valor para la pocicion " + i);
//             s[i] = Integer.parseInt(scanner.nextLine());
//         }
//         System.out.println("vector original: "); 
//         for (int i = 0; i < s.length; i++) {
//             System.out.println(s[i]);
//         }
//         System.out.println("vector invertido: ");
//         for (int i = 0; i < s.length; i++) {
//             resultado[i] = s[s.length - 1 - i];
//             System.out.println(resultado[i]);
//         }
//         scanner.close();
//     }
// }
