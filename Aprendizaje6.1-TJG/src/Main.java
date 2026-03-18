public class Main {
    public static void main( String [] args){
        Videojuego v1 = new Videojuego("God of War", 200000, "Acción", "PS5");
        Videojuego v2 = new Videojuego("Zelda", 180000, "Aventura", "Switch");
        Accesorio a1 = new Accesorio("Control PS5", 350000, "Control");
        Accesorio a2 = new Accesorio("Audífonos Gamer", 120000, "Audífonos");

// Crear cliente y carrito
        Cliente c1 = new Cliente("Samuel", "samuel@gmail.com");
        Carrito carrito = new Carrito(c1);

// Agregar al carrito
        carrito.agregarProducto(v1);
        carrito.agregarProducto(v2);
        carrito.agregarProducto(a1);
        carrito.agregarProducto(a2);

// Ver carrito
        carrito.mostrarCarrito();

// Eliminar uno
        carrito.eliminarProducto("Zelda");
        System.out.println("\nDespués de eliminar Zelda:");
        carrito.mostrarCarrito();
    }
}
