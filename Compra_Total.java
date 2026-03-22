/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.compra_total;
import java.util.Scanner;
/**
 *
 * @author jfern
 */
public class Compra_Total {

    // Función con parámetros y retorno
    public static double calcularTotal(double precio, int cantidad) {
        double total = precio * cantidad;
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir datos al usuario
        System.out.print("Ingrese el precio del producto: ");
        double precio = sc.nextDouble();

        System.out.print("Ingrese la cantidad: ");
        int cantidad = sc.nextInt();

        // Llamada a la función
        double resultado = calcularTotal(precio, cantidad);

        // Mostrar resultado
        System.out.println("El total a pagar es: $" + resultado);
    }
}
