package vista;

import dao.ProductoDAO;
import modelo.Producto;
import servicio.servicio;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductoDAO dao = new ProductoDAO();
        servicio servicio = new servicio();

        System.out.print("Código: ");
        String c = sc.nextLine();

        Producto p = new Producto(c, "TV", "Smart", 1000, 1500, "Electro", 5, true);

        if (servicio.validarProducto(p)) {
            dao.crear(p);
        }
    }
}