/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package laboratorio.pkg6;


import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author rojas
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cliente cliente = null;
        String medioVenta = "";
        List<ItemPedido> items = new ArrayList<>();

        System.out.println("=== Sistema de Ventas - Mat-Noodles SRL ===");

        // 1. Carga de Datos del Cliente con captura de IllegalArgumentException
        while (cliente == null) {
            try {
                System.out.print("Nombre del cliente: ");
                String nombre = sc.nextLine();
                System.out.print("Apellido del cliente: ");
                String apellido = sc.nextLine();
                System.out.print("Email: ");
                String mail = sc.nextLine();
                System.out.print("Teléfono: ");
                String telefono = sc.nextLine();
                System.out.print("Dirección: ");
                String direccion = sc.nextLine();

                cliente = new Cliente(nombre, apellido, mail, telefono, direccion);
            } catch (IllegalArgumentException e) {
                System.out.println("Error de validación: " + e.getMessage() + " Intente de nuevo.\n");
            }
        }

        // 2. Medio de Venta
        while (true) {
            System.out.print("Medio de venta (telefono / web / RS): ");
            medioVenta = sc.nextLine().toLowerCase();
            if (medioVenta.equals("telefono") || medioVenta.equals("web") || medioVenta.equals("rs")) {
                break;
            }
            System.out.println("Medio inválido. Ingrese 'telefono', 'web' o 'rs'.");
        }

        // 3. Carga de productos (Permite múltiples tipos de pasta)
        boolean continuarCargando = true;
        while (continuarCargando) {
            try {
                System.out.println("\n--- Agregar Pasta al Pedido ---");
                System.out.print("Tipo de pasta (fideos al huevo / ravioles / ñoquis / agnolotis): ");
                String tipoPasta = sc.nextLine().toLowerCase().trim();

                // Validación previa para asegurar que el tipo de pasta es correcto
                if (!tipoPasta.equals("fideos al huevo") && !tipoPasta.equals("ravioles") && !tipoPasta.equals("ñoquis") && !tipoPasta.equals("agnolotis")) {
                throw new IllegalArgumentException("El tipo de pasta ingresado no es válido.");
                }

                System.out.print("Ingrese cantidad (Cajas o KG según corresponda): ");
                double cantidadIngresada = sc.nextDouble(); 
                sc.nextLine(); // Limpiar buffer

                // Instanciamos el ítem. Él solo sabe cuánto cobrarse.
                ItemPedido item = new ItemPedido(tipoPasta, cantidadIngresada);
                items.add(item);

                System.out.print("¿Desea agregar otro tipo de pasta? (si/no): ");
                String rta = sc.nextLine();
                if (rta.equalsIgnoreCase("no")) {
                continuarCargando = false;
                }
            } catch (InputMismatchException e) {
            System.out.println("¡Error de entrada (InputMismatchException)! Ingresó letras en lugar de un número.");
            sc.nextLine(); // Limpiar el buffer para evitar bucle infinito
            } catch (PedidoInvalidoException e) {
            System.out.println("¡Error de negocio (PedidoInvalidoException)! " + e.getMessage());
            } catch (IllegalArgumentException e) {
            System.out.println("¡Error de argumento (IllegalArgumentException)! " + e.getMessage());
            }
        }       

        // 4. Mostrar total y resumen del pedido
        System.out.println("\n========================================");
        System.out.println("          RESUMEN DEL PEDIDO            ");
        System.out.println("========================================");
        System.out.println("Cliente: " + cliente.getNombreCompleto());
        System.out.println("Contacto: " + cliente.getTelefono() + " | " + cliente.getMail());
        System.out.println("Dirección de entrega: " + cliente.getDireccion());
        System.out.println("Medio de Origen: " + medioVenta.toUpperCase());
        System.out.println("Detalle de productos:");
        
        double totalCompra = 0;
        for (ItemPedido item : items) {
            System.out.println(item);
            totalCompra += item.calcularSubtotal();
        }
        
        System.out.println("----------------------------------------");
        System.out.println("TOTAL A PAGAR: $" + totalCompra);
        System.out.println("========================================");
        
        sc.close();
    }
    
}
