package components;

import java.util.ArrayList;

// Clase base Producto
class Producto {
    String nombre;
    double precio;
    int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public double calcularSubtotal() {
        return precio * cantidad;
    }
}

// Clase base Cliente
class Cliente {
    String nombre;
    String tipoCliente; // Regular o Premium

    public Cliente(String nombre, String tipoCliente) {
        this.nombre = nombre;
        this.tipoCliente = tipoCliente;
    }

    // Polimorfismo: método que puede ser sobreescrito
    public double aplicarDescuento(double total) {
        return total; // Sin descuento por defecto
    }
}

// Subclase que hereda de Cliente
class ClientePremium extends Cliente {
    public ClientePremium(String nombre) {
        super(nombre, "frecuente");
    }

    // Sobrescritura del método (polimorfismo)
    @Override
    public double aplicarDescuento(double total) {
        return total * 0.9; // 10% de descuento
    }
}

public class TiendaVirtual {
    public static void main(String[] args) {

        // Lista (ArrayList) de productos
        ArrayList<Producto> carrito = new ArrayList<>();
        carrito.add(new Producto("Camiseta", 40000, 2));
        carrito.add(new Producto("Pantalón", 80000, 1));
        carrito.add(new Producto("Gorra", 25000, 1));

        // Crear cliente premium
        Cliente cliente = new ClientePremium("Claudia");

        // Operación: calcular total
        double total = 0;
        for (Producto p : carrito) {
            total += p.calcularSubtotal();
        }

        // Aplicar descuento según tipo de cliente
        double totalConDescuento = cliente.aplicarDescuento(total);

        // Mostrar resultado
        System.out.println("Cliente: " + cliente.nombre);
        System.out.println("Tipo: " + cliente.tipoCliente);
        System.out.println("Total sin descuento: $" + total);
        System.out.println("Total con descuento: $" + totalConDescuento);
    }
}



