/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab01;

/**
 *
 * @author badil
 */
public class mago extends personaje {
    
        private int mana;
     
public mago(String nombre, int vida, int fuerza, int posicion, int mana) {
    super(nombre, vida, fuerza, posicion);
    this.mana = mana;
}

    @Override
    public void Atacar() {

        if (mana <= 0) {  // por cierto no me acuerdo si lo vimos en clase pero use el comando if para plantear escenarios 
            System.out.println(nombre + " no tiene suficiente mana para atacar.");
            return;
        }

        int dano = fuerza * 2;

        System.out.println(nombre + " lanzo un hechizo e hizo "
                + dano + " de dano.");

        mana -= 10;

        if (mana < 0) {
            mana = 0;
        }

        System.out.println("Mana restante: " + mana);
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }
        
    
}
