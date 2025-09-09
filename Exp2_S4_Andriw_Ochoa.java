/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exp2_s4_andriw_ochoa;

import java.util.Scanner;

/**
 *
 * @author andri
 */
public class Exp2_S4_Andriw_Ochoa {

 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Precios base por zona
        final int PRECIO_A = 35000; // Zona A
        final int PRECIO_B = 25000; // Zona B
        final int PRECIO_C = 15000; // Zona C

        // Menú principal con ciclo 'for' (requisito)
        for (;;) {
            System.out.println("=== TEATRO MORO ===");
            System.out.println("1) Comprar entrada");
            System.out.println("2) Salir");
            System.out.print("Elige una opción: ");

            int opcion = sc.nextInt();

            if (opcion == 2) {
                System.out.println("Gracias por visitar el sistema. ¡Hasta luego!");
                break;
            }

            if (opcion != 1) {
                System.out.println("Opción inválida. Intenta nuevamente.\n");
                continue; // vuelve a mostrar el menú
            }

            // ----- Paso 2: Compra de entradas -----

            // Plano simple del teatro
            System.out.println("\n=== Plano del teatro ===");
            System.out.println("[A A A A]  (Zona A - $" + PRECIO_A + ")");
            System.out.println("[B B B B]  (Zona B - $" + PRECIO_B + ")");
            System.out.println("[C C C C]  (Zona C - $" + PRECIO_C + ")\n");

            System.out.println("Zonas: 1) A   2) B   3) C");
            System.out.print("Ingresa el número de la zona: ");
            int zona = sc.nextInt();

            if (zona != 1 && zona != 2 && zona != 3) {
                System.out.println("Zona inválida. Compra cancelada.\n");
                continue; // vuelve al menú
            }

            int precioBase;
            if (zona == 1) {
                precioBase = PRECIO_A;
            } else if (zona == 2) {
                precioBase = PRECIO_B;
            } else {
                precioBase = PRECIO_C;
            }

            System.out.print("Ingresa tu edad: ");
            int edad = sc.nextInt();
            if (edad < 0 || edad > 120) {
                System.out.println("Edad inválida. Compra cancelada.\n");
                continue;
            }

            System.out.println("¿Eres estudiante?  1) Sí   2) No");
            System.out.print("Elige una opción: ");
            int esEstudiante = sc.nextInt();
            if (esEstudiante != 1 && esEstudiante != 2) {
                System.out.println("Opción inválida. Compra cancelada.\n");
                continue;
            }

            // Descuentos: estudiante 10%, tercera edad (>=65) 15%.
            // Se aplica SOLO el mayor de los dos.
            double porcentajeDesc = 0.0;
            if (esEstudiante == 1) {
                porcentajeDesc = 0.10;
            }
            if (edad >= 65 && 0.15 > porcentajeDesc) {
                porcentajeDesc = 0.15;
            }

            // ----- Cálculo con ciclo 'while' (requisito) -----
            double precioFinal = precioBase;
            double descuentoAplicado = 0.0;
            boolean aplicarDescuento = true;

            while (aplicarDescuento) {
                if (porcentajeDesc > 0) {
                    descuentoAplicado = precioFinal * porcentajeDesc;
                    precioFinal = precioFinal - descuentoAplicado;
                }
                aplicarDescuento = false; // una sola iteración
            }

            // ----- Paso 3: Resumen -----
            String nombreZona;
            if (zona == 1) {
                nombreZona = "Zona A";
            } else if (zona == 2) {
                nombreZona = "Zona B";
            } else {
                nombreZona = "Zona C";
            }

            System.out.println("\n=== Resumen de la compra ===");
            System.out.println("Ubicación del asiento: " + nombreZona);
            System.out.println("Precio base: $" + precioBase);
            System.out.println("Descuento aplicado: $" + (int) descuentoAplicado + 
                               " (" + (int) (porcentajeDesc * 100) + "%)");
            System.out.println("Precio final a pagar: $" + (int) precioFinal);
            System.out.println("Gracias por su compra, disfrute la función.\n");

            // ----- Paso 4: Múltiples compras -----
            System.out.println("¿Deseas realizar otra compra?  1) Sí   2) No");
            System.out.print("Elige una opción: ");
            int continuar = sc.nextInt();
            if (continuar != 1) {
                System.out.println("Gracias por usar el sistema. ¡Hasta luego!\n");
                break; // salir del menú
            }

            System.out.println(); // línea en blanco antes del siguiente ciclo del menú
        }

        sc.close();
    }
    
}
