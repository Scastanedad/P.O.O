import java.io.PrintStream;

public class Main {
    public static void main(String[] args) {
        Producto p1 = new Producto("laptop",18000);
        Producto p2 = new Producto("celular",16000);
        Producto p3 = new Producto("protector pantalla", 20000);

        p1.mostrarInfo();
        p2.mostrarInfo();
        p3.mostrarInfo();
    }
}