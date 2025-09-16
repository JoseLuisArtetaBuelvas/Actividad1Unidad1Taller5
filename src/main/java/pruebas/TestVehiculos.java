/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebas;
import vehiculos.Vehiculo;
import vehiculos.Moto;

/**
 *
 * @author Zaduke
 */
public class TestVehiculos {
    public static void main(String[] args) {
        Vehiculo vehiculo = new Vehiculo("Auto");
        Moto moto = new Moto();
        
        // Error de compilación: no se puede acceder a 'tipo' desde otro paquete
        // System.out.println(vehiculo.tipo);  // ERROR
        // System.out.println(moto.tipo);      // ERROR
        
        moto.mostrarTipo();  // Esto funciona porque es método público
    }

}
