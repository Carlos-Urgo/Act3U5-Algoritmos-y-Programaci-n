/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package metodo_burbuja;

import java.util.Scanner;
import javax.swing.JOptionPane;

public class Metodo_Burbuja {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int arreglo[], nElementos, aux;

        nElementos = Integer.parseInt(
                JOptionPane.showInputDialog("Proporcione el tamaño del arreglo")
        );

        arreglo = new int[nElementos];

        for (int i = 0; i < nElementos; i++) {

            System.out.print("Numero " + (i + 1) + ": ");
            arreglo[i] = entrada.nextInt();

        }

        for (int i = 0; i < (nElementos - 1); i++) {
            for (int j = 0; j < (nElementos - 1); j++) {
                if (arreglo[j] > arreglo[j + 1]) {

                    aux = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = aux;

                }
            }
        }

        System.out.println("\nArreglo ordenado en orden creciente:");

        for (int i = 0; i < nElementos; i++) {

            System.out.print(arreglo[i] + " - ");

        }
    }
}