package servicio;

import modelo.Producto;

public class servicio {

    public boolean validarProducto(Producto p) {

        if (p.getCodigo().isEmpty()) {
            System.out.println("Código vacío");
            return false;
        }

        if (p.getPrecioBase() < 0 || p.getPrecioVenta() < 0) {
            System.out.println("Precio inválido");
            return false;
        }

        if (p.getCantidad() < 0) {
            System.out.println("Cantidad inválida");
            return false;
        }

        return true;
    }
}