/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio.pkg6;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Skaynet
 */
public class Pedido {
    private final Cliente cliente;
    private final MedioVenta medioVenta;
    private final List<ItemPedido> items;

    public Pedido(Cliente cliente, MedioVenta medioVenta) {
        if (cliente == null) {
            throw new IllegalArgumentException("El pedido debe tener un cliente válido.");
        }
        if (medioVenta == null) {
            throw new IllegalArgumentException("Debe seleccionar un medio de venta válido.");
        }
        this.cliente = cliente;
        this.medioVenta = medioVenta;
        this.items = new ArrayList<>();
    }

    public void agregarItem(ItemPedido item) {
        if (item == null) {
            throw new IllegalArgumentException("El ítem no puede ser nulo.");
        }
        items.add(item);
    }

    public Cliente getCliente(){return cliente;}
    public MedioVenta getMedioVenta(){return medioVenta;}
    public List<ItemPedido> getItems(){return items;}

    public double calcularTotal(){
        if (items.isEmpty()) {
            throw new ArithmeticException("No se puede calcular el total de un pedido sin ítems.");
        }
        double total = 0;
        for (ItemPedido item : items) {
            total += item.calcularSubtotal();
        }
        return total;
    }

    public double calcularPromedioPorItem() {
        if (items.isEmpty()) {
            throw new ArithmeticException("División por cero al calcular promedio con 0 ítems.");
        }
        return calcularTotal() / items.size();
    }
}