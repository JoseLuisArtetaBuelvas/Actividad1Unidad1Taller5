/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculos;

/**
 *
 * @author Zaduke
 */
public class Moto extends Vehiculo {
    public Moto() {
        super("Motocicleta");
    }
    
    public void mostrarTipo() {
        System.out.println("Tipo: " + tipo);  // Accesible porque está en el mismo paquete
    }

}
