import java.util.ArrayList;

public class Carrito {
    private Cliente cliente;
    private ArrayList <Producto> productos;
    public Carrito( Cliente cliente){
        this.cliente = cliente;
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p){
        productos.add(p);
    }

    public void eliminarProducto( String productoNombre){
        for (int i = 0; i < productos.size(); i++) {
            if ( productos.get(i).getNombre().equals(productoNombre)){
                productos.remove(i);
                return;
            }

        }
    }

    public double calcularTotal(){
        double s = 0;
        for (int i = 0; i < productos.size(); i++) {
            s += productos.get(i).getPrecio();
        }
        return s;
    }
    public void mostrarCarrito(){
        System.out.println("=== Carrito de "+cliente.getNombre()+" ===");
        for ( Producto p: productos){
            p.mostrarInfo();
        }
    }
}

