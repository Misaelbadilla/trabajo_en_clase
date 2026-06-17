/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab01;

import java.time.LocalDate;
import java.time.Period;
import java.util.Date;
/**
 *
 * @author badil
 */
public class persona {
 private String nombre;
    private LocalDate fechaNacimiento;
    private int edad;     
     

    
    persona(String nombre, LocalDate fechaNacimiento) {
    this.nombre = nombre;
    this.fechaNacimiento = fechaNacimiento;    
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechanacimiento() {
        return fechaNacimiento;
    }

    public void setFechanacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

   public int getEdad() {
        // ALGORITMOS
        //1. Necesito la fecha de nacimiento
        if (this.fechaNacimiento == null) {
            return 0;
        }
        
        //2. Necesito la fecha actual
        LocalDate hoy = LocalDate.now();
        
        //3. Calculo la diferencia entre las fechas
        int yNow = hoy.getYear();
        int yFecNam = fechaNacimiento.getYear();
        
        //System.out.println(yNow);
        //System.out.println(yFecNam);
        
        Period periodo = Period.between(fechaNacimiento, hoy);
         //return yNow - yFecNam;
         return periodo.getYears();
    }    
    

   
   
    public persona(String nombre, Date fechanacimiento) {
        this.nombre = "NO INDICA NOMBRE";
        this.fechaNacimiento = LocalDate.now();
    }
    
       public String toString2() {
        return "Persona{" + "nombre=" + nombre + ", fechaNacimiento=" + fechaNacimiento + ", edad=" + edad + '}';
    }  

    
    //quiere decir que esto sobre escribiendo
    @Override
public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(nombre).append(" Edad: ").append(getEdad());
    return sb.toString();
}

public void Saludar() {
    StringBuilder sb = new StringBuilder();
    sb.append("Hola soy ");
    sb.append(nombre);
    sb.append(" y tengo ");
    sb.append(getEdad());
    sb.append(" años");

    System.out.println(sb.toString());
}
}
