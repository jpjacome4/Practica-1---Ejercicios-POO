/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_1;
 
/**
 *
 * @author labesp
 */
public class CuentaBancaria {
    String nombre;
    String apellido;
    String tipo_cuenta;
    double saldo = 0;

    public CuentaBancaria(String nombre, String apellido, String tipo_cuenta, double saldo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.tipo_cuenta = tipo_cuenta;
        this.saldo = saldo;
    }
    
    
    public void despositar(double deposito){
        saldo = deposito + saldo;
        System.out.println("Tu saldo actual es de: " + saldo);
    }
    
    public void retirar(double retiro){
        if(retiro<saldo){
            saldo = saldo - retiro;
            System.out.println("Tu saldo actual es de: " + saldo);
        }else{
            System.out.println("El monto supera el saldo.");
        }
    }
    
    public void mostrarSaldo(){
        System.out.println("Titular de la cuenta: " + nombre + " " + apellido);
        System.out.println("Tipo de cuenta: "+tipo_cuenta);
        System.out.println("Saldo: "+saldo);
    }
}
