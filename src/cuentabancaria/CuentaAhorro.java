
package cuentabancaria;



public class CuentaAhorro extends CuentaDeBanco {
    private static int contador;
    private double tasaInteres;

    public CuentaAhorro(String titular, double saldo) {
        super(titular, saldo);
        ajustarInteres();
        ++contador;
    } 
    

    public static int getContador() {
        return contador;
    }
    
    
    public double getTasaInteres() {
        return tasaInteres;
    }

    public void setTasaInteres(double tasaInteres) {
        this.tasaInteres = tasaInteres;
    }   
    
    @Override
    public void depositar(double cantidad){
        if(cantidad > 0){
            double interes = this.saldo * tasaInteres;
            this.saldo += cantidad + interes;
            ajustarInteres();
            
        } else {
            System.out.println("/Cantidad Incorrecta/ Invalida");
        }
    }
    
    @Override
    public void retirar(double cantidad){
        if(cantidad <= this.saldo){
            this.saldo -= cantidad;
            ajustarInteres();
        } else {
            System.out.println("/Fondos Insuficientes actualmente");
        }
    }    
    
    private void ajustarInteres(){
         if (saldo >= 10000000) {
            this.tasaInteres = 0.17;
        } else if (saldo >= 5000000) {
            this.tasaInteres = 0.13;
        } else if (saldo >= 1000000) {
            this.tasaInteres = 0.10;
        } else if (saldo >= 250000) {
            this.tasaInteres = 0.05;
        } else {
            this.tasaInteres = 0.03; 
        }
    };
    
    

    @Override
    public void mostrarDatos() {
        System.out.println();
        System.out.println("CUENTA DE AHORROS.../////////////////////////////////////////////////////////////////////");
        System.out.println("CUENTA DE AHORROS");
        System.out.println("Propietario de la cuenta: " + getTitular() + " <> Fecha Apertura: " + getFecha());
        System.out.println("Numero de la Cuenta Bancaria: " + getNumCuenta());
        System.out.println("Balance en la cuenta: " + getSaldo() + " <> Interes Actual: " + this.tasaInteres);
        System.out.println("/////////////////////////////////////////////////////////////////////");        
        System.out.println();
    }
    
}
