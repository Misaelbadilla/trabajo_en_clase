/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab01;

/**
 *
 * @author badil
 */
 // por cierto el barbaro es es sustituto del guerrero porque a la hora de hacer la clase me equivoque y no le di herencia

public class barbaro extends personaje {

    public barbaro(String nombre, int vida, int fuerza, int posicion) {
        super(nombre, vida, fuerza, posicion);
    }
 
    public barbaro (personaje p){
    super (p.nombre, p.vida, p.fuerza, p.posicion);
    } 
    
    
    @Override
    public void Atacar (){
        System.out.println(nombre + " ataco y hizo " + (getFuerza()/50) + " dano.");

    }      
    
    
}
