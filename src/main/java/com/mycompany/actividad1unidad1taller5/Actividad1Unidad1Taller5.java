/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividad1unidad1taller5;

/**
 *
 * @author Zaduke
 */
public class Actividad1Unidad1Taller5 {

    public static void main(String[] args) {
        Producto producto = new Producto("Laptop", 1500.0, 10);
        producto.mostrarInfo();
        
        // Accediendo a las propiedades directamente
        System.out.println("Acceso directo al nombre: " + producto.nombre);
        System.out.println("Acceso directo al precio: " + producto.precio);
        System.out.println("Acceso directo al stock: " + producto.stock);

        Persona persona = new Persona("Juan", 25);
        
        // Acceso a atributo privado - ERROR
        // System.out.println(persona.nombre);  // ERROR: no se puede acceder
        
        // Acceso a atributo de paquete - OK
        System.out.println("Edad (acceso directo): " + persona.edad);
        persona.edad = 26;  // Se puede modificar directamente
        System.out.println("Nueva edad: " + persona.edad);
        
        // Acceso a atributo privado usando métodos públicos - OK
        System.out.println("Nombre (usando getter): " + persona.getNombre());
        persona.setNombre("Pedro");
        System.out.println("Nuevo nombre: " + persona.getNombre());
        
        System.out.println("\nDiferencias:");
        System.out.println("- private: Solo accesible dentro de la misma clase");
        System.out.println("- default (paquete): Accesible dentro del mismo paquete");

    }
}
