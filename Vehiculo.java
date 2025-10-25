/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_2;

/**
 *
 * @author labesp
 */
public class Vehiculo {
    String marca;
    String modelo;
    String estado;
    int año_fab;
    boolean matricula = false;

    public Vehiculo(String marca, String modelo, String estado, int año_fab) {
        this.marca = marca;
        this.modelo = modelo;
        this.estado = estado;
        this.año_fab = año_fab;
    }
    
    public void revisionVehicular(){
        System.out.println("___________________________________________________");
        año_fab = 2025 - año_fab;
        if(año_fab <= 3){
            estado = "nuevo";
            System.out.println("El auto tiene " + año_fab + " años");
            System.out.println("El estado del auto esta: " + estado);
        }else if(año_fab > 3 && año_fab <= 5){
            estado = "semi nuevo";
            System.out.println("El auto tiene " + año_fab + " años");
            System.out.println("El estado del auto esta: " + estado);
        }else if(año_fab > 5 && año_fab <= 10){
            estado = "usado bueno";
            System.out.println("El auto tiene " + año_fab + " años");
            System.out.println("El estado del auto esta: " + estado);
        }else if(año_fab > 10 && año_fab <= 20){
            estado = "regular";
            System.out.println("El auto tiene " + año_fab + " años");
            System.out.println("El estado del auto esta: " + estado);
        }else if(año_fab > 20){
            estado = "usado malo";
            System.out.println("El auto tiene " + año_fab + " años");
            System.out.println("El estado del auto esta: " + estado);
        }else if(año_fab > 30){
            estado = "descontinuado";
            matricula = false;
            System.out.println("El auto tiene " + año_fab + " años");
            System.out.println("El estado del auto esta: " + estado);
            System.out.println("Se quito la matricula y se sacara de circulacion");
            
        }
    }
    
    public void matricular(){
        System.out.println("___________________________________________________");
        if(estado.equals("usado malo") || estado.equals("descontinuado")){
            matricula = false;
            System.out.println("ERROR......");
            System.out.println("El estado del auto es muy malo para ser matriculado.");
        } else{
            matricula = true;
            System.out.println("EXITO......");
            System.out.println("El vehiculo ha sido matriculado.");
        }
    }
    
    public void mostraDatos(){
        System.out.println("___________________________________________________");
        System.out.println("========DATOS DEL VEHICULO========");
        System.out.println("La marca del vehiculo es: " + marca);
        System.out.println("El modelo del vehiculo es: " + modelo);
        System.out.println("El estado del vehiculo es: " + estado);
        System.out.println("El año de fabricacion del vehiculo es: " + año_fab);
        if(matricula){
            System.out.println("El auto esta matriculado");
        }else{
            System.out.println("El auto no esta matriculado");
        }
    }
}
