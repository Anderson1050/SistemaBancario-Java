package cuentabancaria;

import java.util.Date;

public abstract class CuentaDeBanco {    
    private int contador = 0;
    protected double saldo;
    private String numCuenta;
    protected String titular;
    protected String fecha;
    final Date thisDate = new Date();
    

    public CuentaDeBanco(String titular, double saldo) {
        this.numCuenta = generarCuenta();
        this.titular = titular;
        this.saldo = saldo;
        this.fecha = String.valueOf(thisDate);             
    }
    
    //Static method, para generar numeros de cuenta unicos
    private String generarCuenta(){
        String cuenta = "1050" + "0000" + "000" + String.valueOf(++contador) ;        
        return cuenta;
    };
    
    //Métodos comunes para todas las cuentas
    public void depositar(double cantidad){
        this.saldo += cantidad;        
    };
    
    
    public void retirar(double cantidad){
        if(cantidad <= this.saldo){
            this.saldo -= cantidad;
        } else {
            System.out.println("Fondos insuficientes");
        }
    };    
    
    //Getters and Setters

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getNumCuenta() {
        return numCuenta;
    }

    public void setnumCuenta(String numCuenta) {
        this.numCuenta = numCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String Fecha) {
        this.fecha = Fecha;
    }      

    
    public abstract void mostrarDatos();
    
}