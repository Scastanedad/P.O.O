public class Main {
    public static void main (String[] args){
        Carro c = new Carro("honda", 80, 4);
        Moto m = new Moto("kawasaki", 120, false);

        m.mostrarInfo();
        c.mostrarInfo();
    }
}
