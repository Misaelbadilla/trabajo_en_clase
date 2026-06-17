/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab01;

/**
 *
 * @author badil
 */
public class personaje {
    String nombre;
    int vida;
    int fuerza;
    int posicion;
    int mana;
    
    public personaje() {
    }

    public personaje(String nombre, int vida, int fuerza, int posicion) {
        this.nombre = nombre;
        this.vida = vida;
        this.fuerza = fuerza;
        this.posicion = posicion;
        this.mana = mana;
    }
    
    
    public void Atacar (){
        System.out.println(nombre + " ataco y hizo " + (getFuerza()/2) + " daño.");

    }
    
    public void Moverse (){
        Moverse(1);
    }
    
    public void Moverse (int numpasos){
        posicion += numpasos;
    }
    

    
    public void Turno (){
    System.out.println("Nombre: " + nombre);
    System.out.println("Vida: " + vida);
    System.out.println("Posicion: " + posicion);

    Moverse();

    System.out.println(nombre + " avanzo a la posicion " + posicion);

    Atacar();
    }
    
    public static void main(String[] args){
               personaje p = new personaje();
        System.out.println(p.posicion);
        p.Moverse();
        p.Moverse(10);
        p.Moverse(4);
        System.out.println(p.posicion);
        p.Atacar();
 
        
    }

    
    
    
public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public int getPosicion() {
        return posicion;
    }

    public void setPosicion(int posicion) {
        this.posicion = posicion;
    }
}

