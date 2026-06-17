/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clase2;

import java.util.Arrays;
import javax.swing.JOptionPane;

/**
 *
 * @author badil
 */
public class meses {
    String[] meses ={null,"ENE","FEB","MAR","ABR","MAY","JUN","JUL","AGO","SEP","OCT","NOV","DIC"};
  
    public static void main(String[] args) {
        meses m = new meses();
        
        try{
                    
            String entrada= JOptionPane.showInputDialog(null, "tamano del arreglo");
            
            int mes = Integer.parseInt(entrada);

            JOptionPane.showMessageDialog(
                    null,
                    "el mes es: " + m.meses[mes]);
            
        }catch(NumberFormatException e){
        
                    JOptionPane.showMessageDialog(
                    null,
                    "Error: debe ingresar un número válido"
            );
                    
                            
        } catch (ArrayIndexOutOfBoundsException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error: el numero debe de estar entre el 1 al 12"
            );

        while(){
        
        }
        
        
        }
        


        //int mes= 1;
        
        //JOptionPane.showMessageDialog(null, m.meses, "Meses", JOptionPane.ERROR_MESSAGE);
        //JOptionPane.showMessageDialog(println.m.mese[i]);
        
        //String size= JOptionPane.showInputDialog(null, "tamano del arreglo");
        
        //System.out.println(Arrays.toString(m.meses));
        //System.out.println(m.meses[mes]);
        
        
        //for (int i = 1; i < m.meses.length; i++) {
           // System.out.println(m.meses[i]);
        
        
    }
}
