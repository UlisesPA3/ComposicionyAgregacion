package Tarea;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Tienda unaTienda = new Tienda("Uameros", "Leticia Mejia Mora", "MEML680211GG8" );

        Producto producto1 = new Producto(30, "Refresco de Manzana");
        Producto producto2 = new Producto(40, "Agua mineral");
        Producto producto3 = new Producto(50, "Pan de caja");
        Producto producto4 = new Producto(80, "Cereal de arroz inflado");
        Producto producto5 = new Producto(600, "Caja de Aceite Vegetal");

        unaTienda.agregarProductos(producto1);
        unaTienda.agregarProductos(producto2);
        unaTienda.agregarProductos(producto3);
        unaTienda.agregarProductos(producto4);
        unaTienda.agregarProductos(producto5);

        System.out.println(unaTienda + "\n");
        unaTienda.mostrarInventario();
        System.out.println("\n");
        System.out.println("Total: " + unaTienda.obtenerTotal()+ "\n");
        unaTienda.filtrarProductos(75.50);
        unaTienda.filtrarProductos("pan de CAJA");
        System.out.println("Ganancia: " + unaTienda.obtenerGanancia()+ "\n");



        //2. Ejemplo Tienda2
        Tienda tiendita = new Tienda("Upita", "Juan Nepomuceno", "JNMS5572041055");

        //Segunda forma para agregar produtos
        List<Producto> productitos = new ArrayList<>();

        productitos.add(new Producto(18, "Maruchan de Camaron"));
        productitos.add(new Producto(15, "Chetos flaminjot"));
        productitos.add(new Producto(17, "Leche de vainilla"));
        productitos.add(new Producto(200,"Six de Miller"));
        productitos.add(new Producto(19, "Trikitrakatelas"));
        productitos.add(new Producto(5, "Rico Pollo"));
        productitos.add(new Producto(48, "Monster Blanco"));

        for(Producto productito: productitos){
            tiendita.agregarProductos(productito);
        }


        System.out.println(tiendita + "\n");
        tiendita.mostrarInventario();
        System.out.println("\n");
        System.out.println("Total: " + tiendita.obtenerTotal()+ "\n");
        tiendita.filtrarProductos(18.99);
        tiendita.filtrarProductos("TrIkItRaKaTeLaS");
        System.out.println("Ganancia: " + tiendita.obtenerGanancia()+ "\n");
    }
}
