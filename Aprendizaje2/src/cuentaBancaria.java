public class cuentaBancaria {
    private String titular;
    private  double saldo;
    public cuentaBancaria(String Titular, double Saldo){
        this.titular = Titular;
        this.saldo = Saldo;
    }

    public double getSaldo(){
        return this.saldo;
    }

    public String getTitular(){
        return this.titular;
    }

    public void setTitular(String Titular){
        if (Titular != null && !Titular.isEmpty() ){
            this.titular = Titular;
        }
    }

    public void setSaldo( double Saldo){
        if (Saldo >0){
            this.saldo = Saldo;
        }
    }

    public void depositar( double deposito){
        if (deposito >0){
            this.saldo += deposito;
        } else {
            System.out.println("Deposito invalido");
        }
    }

    public void mostrarCuenta(){
        System.out.println("Sr. "+titular + ", su saldo es "+ saldo);
    }
}
