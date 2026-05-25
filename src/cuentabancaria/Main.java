
package cuentabancaria;

import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<CuentaDeBanco> cuentas = new ArrayList<>(); 
        
        int userInput = 0;        
        
        do {            
            MenuPrincipal();
            userInput = Integer.parseInt(scan.nextLine());           
            
            
            switch (userInput) {
            case 1: //ADMIN BANCARIO 
                  
                do{
                    gerenteBancarioMenu();
                    userInput = Integer.parseInt(scan.nextLine());
                    switch (userInput) {
                    case 1: //CREAR CUENTA BANCARIA
                        System.out.println("\n¿Tipo de cuenta?");
                        System.out.println("1. Ahorros <> 2. Corriente");
                        userInput = Integer.parseInt(scan.nextLine());
                        switch (userInput) {
                            case 1: //AHORROS 
                                System.out.print("\nNombre del Propietario: ");
                                String nombre = scan.nextLine();
                                System.out.print("Deposito Inicial: ");
                                double deposito = Double.parseDouble(scan.nextLine());                                
                                cuentas.add(new CuentaAhorro(nombre, deposito));
                                //Confirmar la Cuenta Agregada!
                                System.out.println("\nCuenta Creada Exitosamente");
                                cuentas.get(cuentas.size()-1).mostrarDatos();
                                
                                break;
                            case 2: //CORRIENTE
                                System.out.print("Nombre del Propieatrio: ");
                                String nombreC = scan.nextLine();
                                System.out.print("Deposito Inicial: ");
                                double depositoC = Double.parseDouble(scan.nextLine());
                                cuentas.add(new CuentaCorriente(nombreC, depositoC));
                                //Confirmar la Cuenta Agregada!
                                System.out.println("\nCuenta Creada Exitosamente");
                                cuentas.get(cuentas.size()-1).mostrarDatos();                                
                                
                                break;                           
                            default:
                                System.out.println("Opcion Invalida, intente nuevamente");
                        }
                    case 2: //MODIFICAR CUENTA BANCARIA
                        if(!cuentas.isEmpty()){
                            System.out.print("\nNúmero de la Cuenta Bancaria:");
                            String cuenta = scan.nextLine();
                            int index = -1;
                            for (CuentaDeBanco account : cuentas) {
                                if(account.getNumCuenta().equals(cuenta)){
                                    index = cuentas.indexOf(account);
                                }
                            }

                            if(index != -1){
                                cuentas.get(index).mostrarDatos();

                                do {
                                    menuModificarCuenta();
                                    userInput = Integer.parseInt(scan.nextLine());

                                    switch (userInput) {
                                    case 1://Modificar TITULAR
                                        System.out.println("Nombre Prropietario: ");
                                        System.out.print(">>");
                                        String nuevoNombre = scan.nextLine();
                                        cuentas.get(index).setTitular(nuevoNombre);

                                        

                                        break;
                                    case 2://Modificar SALDO
                                        System.out.println("Nuevo Balance de la Cuenta: ");
                                        System.out.print(">>");
                                        double nuevoSaldo = Double.parseDouble(scan.nextLine());
                                        cuentas.get(index).setSaldo(nuevoSaldo);
                                        System.out.println("...");
                                        cuentas.get(index).mostrarDatos();

                                        break;
                                    case 3://Menu ANTERIOR
                                        if(index != -1){
                                            System.out.println("...");
                                            cuentas.get(index).mostrarDatos();

                                        } else {
                                            System.out.println("Sin acciones");
                                        }
                                        System.out.println("...");
                                        userInput = 3;
                                        break;
                                    default:
                                        System.out.println("Opcion Invalida, intente nuevamente");
                                        break;
                                }
                                }while(userInput != 3);



                            } else {
                                System.out.println("\nNúmero de Cuenta Bancaria Incorrecta");
                            }
                        } else {
                            System.out.println("Sin cuentas por el momento");
                        }
                        
                        
                        break;
                       
                    case 3: //ELIMINAR CUENTA BANCARIA
                        if(cuentas.isEmpty()){
                            System.out.println("Sin cuentas registradasd por el momento");
                            break;
                        };
                        System.out.println("Número de Cuenta Bancaria a modificar: ");
                        String cuentaRemover = scan.nextLine();
                        int indexDel = -1;
                        
                        for (CuentaDeBanco account : cuentas) {
                            if(account.getNumCuenta().equals(cuentaRemover)){
                                indexDel = cuentas.indexOf(account);
                            }                            
                        }
                        
                        if(indexDel != -1){
                            System.out.println("...");
                            cuentas.get(indexDel).mostrarDatos();
                            cuentas.remove(indexDel);
                            System.out.println("Cuenta Eliminada");
                        } else {
                            System.out.println("Número de Cuenta Invalido!");
                        }                        
                        
                        
                        break;
                    case 4: //VOLVER MENU ANTERIOR 
                        System.out.println("...");
                        break;                  
                        
                        
                    default:
                        System.out.println("Opcion Invalida, intente nuevamente");;
                    }
                }while(userInput != 4);
  
                break;
                
            case 2: //USUARIO DEL BANCO
                System.out.print("\nNúmero de Cuenta del Cliente:  ");
                String userAccount = scan.nextLine();
                int indexUser = -1;
                
                for (CuentaDeBanco cuenta : cuentas) {
                    if(cuenta.getNumCuenta().equals(userAccount)){
                        indexUser = cuentas.indexOf(cuenta);
                        
                    }
                }
                
                if(indexUser != -1) {
                    String welcome = "\nPROPIETARIO DE CUENTA BANCARIA" + cuentas.get(indexUser).getTitular() + " a tu CUENTA BANCARIA";
                    System.out.println(welcome.toUpperCase());
                    do{
                        
                        subMenuUsuario();
                        userInput = Integer.parseInt(scan.nextLine());  
                        switch (userInput) {
                            case 1: //Consultar Saldo
                                System.out.println("\n...");
                                double currentSaldo = cuentas.get(indexUser).getSaldo();                              
                                System.out.println("\nEl balance actual en su cuenta es: $" + currentSaldo );                              
                                
                                
                                break;
                            case 2: //Depositar
                                System.out.println("\nDepositando Dinero en Efectivo...");
                                System.out.print("Balance Actual: $" + cuentas.get(indexUser).getSaldo() + "\nEntre la cantidad a depositar: ");
                                double deposito = Double.parseDouble(scan.nextLine());
                                cuentas.get(indexUser).depositar(deposito);
                                System.out.print("Nuevo Saldo de la Cuenta: " + cuentas.get(indexUser).getSaldo());    
                                System.out.println();

                                break;
                            case 3: //Retirar
                                System.out.println("\nRetirando Dinero en Efectivo...");
                                System.out.println("Balance Actual: $" + cuentas.get(indexUser).getSaldo());
                                System.out.print("\nCantidad a retirar: ");
                                double retiro = Double.parseDouble(scan.nextLine());
                                cuentas.get(indexUser).retirar(retiro);
                                System.out.print("Nuevo Saldo de la Cuenta: " + cuentas.get(indexUser).getSaldo());  
                                System.out.println();

                                break;
                            case 4: //Menu Anterior

                                break;
                            default:
                                System.out.println("Opcion Invalida, INTENTE NUEVAMENTE");
                        }

                    }while(userInput != 4);
                } else {
                    System.out.println("/Número de Cuenta Incorrecto, INTENTE NUEVAMENTE");
                }
                
                
                break;
            case 3: //SALIR DEL PROGRAMA 
                System.out.println("Gracias por usar mi programa!");
                System.exit(0);
                break;
            default: //Repeat
                System.out.println("Opcion No disponible, seleccione 1 o 2");
            }
        } while(userInput != 3);
        
        
    }    

    private static void MenuPrincipal(){
        
        System.out.println("////////////////////////Menu-Principal//////////////////////////////");
        System.out.println("1. Administrador Bancario");
        System.out.println("2. Cliente Bancario");
        System.out.println("3. Salir del Programa");
        System.out.println();        
    };

    private static void gerenteBancarioMenu(){
        
        System.out.println("//////////////////////////////Menu-Opciones Gerente Bancario///////////////////////////");    
        System.out.println("1. Crear Nueva Cuenta");
        System.out.println("2. Modificar Cuenta");
        System.out.println("3. Eliminar Cuenta");
        System.out.println("4. Volver Atras");
        System.out.println();        
    };

    private static void subMenuUsuario(){
        System.out.println("///////////////////////////////Menu-Usuario Bancario///////////////////////////////");
        System.out.println("1. Consultar Balance Disponible");
        System.out.println("2. Depositar Efectivo");
        System.out.println("3. Retirar Efectivo");
        System.out.println("4. Volver Atras");
        System.out.println();      
    };
    
    private static void menuModificarCuenta(){
        System.out.println("/////////////////////////////Modificar Cuenta/////////////////////////////////");
        System.out.println("1. Modificar Propietario");  
        System.out.println("2. Modificar Balance");  
        System.out.println("3. Volver Atras");
        System.out.println();        
    };
    
    
    
} // End main class

