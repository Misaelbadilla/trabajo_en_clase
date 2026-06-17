/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab01;

import java.time.LocalDate;
import java.time.Period;
import java.util.Date;


public class Lab01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // por cierto el barbaro es es sustituto del guerrero porque a la hora de hacer la clase me equivoque y no le di herencia


barbaro Turboman = new barbaro("Turboman", 200, 50, 0);
mago merlin = new mago("Merlin", 150, 40, 0, 30);

while (merlin.getMana() > 0) {  // busque la forma para repetir el turno y di con el comando while, por eso lo use para repetir lo hasta que el mana se agote  

    Turboman.Turno();
    
System.out.println("------------------");

    merlin.Turno();

    System.out.println("------------------");
}
}


    }
    
