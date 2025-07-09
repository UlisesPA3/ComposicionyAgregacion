package Tarea;

import java.util.ArrayList;

public class Tienda {

    private String nombre;
    private Propietario unProprie;
    private ArrayList<Producto> lista;

    public Tienda() {
        unProprie = new Propietario();
        lista = new ArrayList<>();
    }

    public Tienda(String nombre, String nombreProprietario, String rfc) {
        this.nombre = nombre;
        unProprie = new Propietario(nombreProprietario, rfc);
        lista = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public Propietario getUnProprie() {
        return unProprie;
    }

    public void setUnProprie(String nombreProprietario, String rfc) {
        unProprie.setNombreProprietario(nombreProprietario);
        unProprie.setRfc(rfc);
    }

    public ArrayList<Producto> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Producto> lista) {
        this.lista = lista;
    }

    public void agregarProductos(Producto producto) {
        lista.add(producto);
    }

    public void mostrarInventario() {
        System.out.println("\t\tProductos");

        if (lista.isEmpty()) {
            System.out.println("No hay productos en el inventario");
            return;
        }
        for (Producto producto : lista) {
            System.out.println(producto.getDescripcion());
        }
    }

    public double obtenerTotal() {
        double total = 0;
            for (Producto producto : lista){
            total += producto.getCostoVenta();
        }
        return total;
    }

    public void filtrarProductos(String filtro){
        for(Producto prouducto : lista) {
            if (prouducto.getDescripcion().toLowerCase().contains(filtro.toLowerCase())) {
                System.out.println(prouducto);
            }
        }
    }

    public void filtrarProductos(double precioMinimo) {
        for (Producto producto : lista) {
            if (producto.getCostoVenta() > precioMinimo) {
                System.out.println(producto);
            }
        }
    }

    public double obtenerGanancia(){
        double costoTotal = obtenerTotal();
        return costoTotal * 0.20;
    }

    @Override
    public String toString() {
      String resultado = "____________Tienda: " + nombre + "____________\n";
            resultado += "Propietario -> " + unProprie.getNombreProprietario() + ", RFC -> " + unProprie.getRfc() + "\n";
            resultado += "INVENTARIO\n";
            resultado += "[\n";

            for(Producto producto : lista){
                resultado += producto.toString() + ",\n";
            }
            resultado += "]";
            return resultado;
    }
}
