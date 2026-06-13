/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio.pkg6;

/**
 *
 * @author rojas
 */
public class ItemPedido {
    private String tipoPasta; // fideos al huevo, ravioles, ñoquis, agnolotis
    private double cantidad;  // Puede ser entera (cajas) o con coma (kg)
    private double precioUnitario; // Para poder calcular el total

    public ItemPedido(String tipoPasta, double cantidad) throws PedidoInvalidoException {
        this.tipoPasta = tipoPasta;
        asignarPrecioUnitario(this.tipoPasta);
        validarYAsignarCantidad(tipoPasta, cantidad);
    }
    
    private void asignarPrecioUnitario(String tipoPasta) {
        switch (tipoPasta) {
            case "fideos al huevo":
                this.precioUnitario = 4200.0; // Precio por kg
                break;
            case "ñoquis":
                this.precioUnitario = 4500.0; // Precio por kg
                break;
            case "ravioles":
                this.precioUnitario = 5300.0; // Precio por caja
                break;
            case "agnolotis":
                this.precioUnitario = 5800.0; // Precio por caja
                break;
            default:
                // Si por alguna razón pasa los filtros previos, lanzamos excepción
                throw new IllegalArgumentException("El tipo de pasta '" + tipoPasta + "' no está en la lista de precios.");
        }
    }

    private void validarYAsignarCantidad(String tipoPasta, double cantidad) throws PedidoInvalidoException {
        if (tipoPasta.equalsIgnoreCase("ravioles") || tipoPasta.equalsIgnoreCase("agnolotis")) {
            // Si el double tiene decimales (ej: 2.5), no es un entero válido para cajas
            if (cantidad % 1 != 0) {
                throw new PedidoInvalidoException("La cantidad de cajas no puede ser un número con coma.");
            }
            if (cantidad <= 0) {
                throw new PedidoInvalidoException("La cantidad de cajas debe ser mayor a 0.");
            }
            this.cantidad = cantidad;

        } else  {
            //if (tipoPasta.equalsIgnoreCase("fideos al huevo") || tipoPasta.equalsIgnoreCase("ñoquis"))
            if (cantidad <= 0) {
                throw new PedidoInvalidoException("Los kg deben ser mayor a 0.");
            }
            if (cantidad > 10) {
                throw new PedidoInvalidoException("Los kg no pueden superar los 10kg.");
            }
            this.cantidad = cantidad;
        }
    }

    public double calcularSubtotal() {
        return this.cantidad * this.precioUnitario;
    }

    @Override
    public String toString() {
        String unidad = (tipoPasta.equals("ravioles") || tipoPasta.equals("agnolotis")) ? " cajas" : " kg";
        return "- " + tipoPasta + ": " + cantidad + unidad + " (Precio Unitario: $" + precioUnitario + ") -> Subtotal: $" + calcularSubtotal();
    }
}
