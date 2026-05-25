
package cuentabancaria;


public class CuentaCorriente extends CuentaDeBanco {
    private double limiteSobregiro;
    private static int contador;

    public CuentaCorriente(String titular, double saldo) {
        super(titular, saldo);
        ++contador;
        ajustarSobregiro();
    }  
        
     private void ajustarSobregiro() {
        if (saldo >= 10000000) {
            this.limiteSobregiro = saldo * 0.10;
        } else if (saldo >= 5000000) {
            this.limiteSobregiro = saldo * 0.08;
        } else if (saldo >= 250000) {
            this.limiteSobregiro = saldo * 0.04;
        } else if (saldo >= 100000) {
            this.limiteSobregiro = saldo * 0.02;
        } else {
            this.limiteSobregiro = 0;
        }
    }
    

    public static int getContador() {
        return contador;
    }

    public double getLimiteSobregiro() {
        return limiteSobregiro;
    }

    public void setLimiteSobregiro(double limiteSobregiro) {
        this.limiteSobregiro = limiteSobregiro;
    }       
    
    @Override
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            this.saldo += cantidad;
            ajustarSobregiro();
        } else {
            System.out.println("/Cantidad Incorrecta/ Invalida");
        }
    }

    @Override
    public void retirar(double cantidad) {
        if (cantidad > 0 && (saldo + limiteSobregiro) >= cantidad) {
            saldo -= cantidad;
            ajustarSobregiro();
        } else {
            System.out.println("/Fondos Insuficientes actualmente");
        }
    }
    
    @Override
    public void mostrarDatos() {
        System.out.println();
        System.out.println("CUENTA CORRIENTE.../////////////////////////////////////////////////////////////////////////");        
        System.out.println("Propietario de la cuenta: " + getTitular() + " <> Fecha Apertura: " + getFecha());
        System.out.println("Número de la Cuenta Bancaria: " + getNumCuenta());
        System.out.println("Balance en la Cuenta: " + getSaldo());
        System.out.println("/////////////////////////////////////////////////////////////////////////////////////");
        System.out.println();
    }
    
    
    
}
