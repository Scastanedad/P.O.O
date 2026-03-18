 public class Main {
    public static void main(String[] args) {
        cuentaBancaria ct1 = new cuentaBancaria("samuel", 20000);
        ct1.depositar(100);
        ct1.depositar(-1);
        ct1.mostrarCuenta();
    }
}