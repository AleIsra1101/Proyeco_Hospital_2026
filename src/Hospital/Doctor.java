/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hospital;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Doctor extends Persona{
private String Especialidad;
private String Usuario;
Scanner leer=new Scanner(System.in);

    public Doctor() {
    }

    public Doctor(String Especialidad, String Usuario) {
        this.Especialidad = Especialidad;
        this.Usuario = Usuario;
    }public Doctor(String nombre, String ci, String fechaNacimiento, String especialidad) {
    // 1. Le pasamos los datos heredados a la clase abstracta Persona
    setNombre(nombre);
    setCi(ci);
    setFechaNacimiento(fechaNacimiento);
    
    // 2. Asignamos la especialidad propia del Doctor
    this.Especialidad = especialidad;
    
    // 3. Generamos el usuario automáticamente usando el método de lógica
    // (Asegúrate de tener el método generarCodigo() en Doctor o heredado)
    this.Usuario = generarUsuario(); 
}   
    @Override
    public void RegistrarDatos() {
          System.out.println("Digite el Nombre Completo del Doctor");
        setNombre(leer.nextLine());
        System.out.println("Digite el C.I. del Doctor");
        setCi(leer.nextLine());
        System.out.println("Digite la fecha de Nacimiento de la persona dd/mm/aaaa");
        setFechaNacimiento(leer.nextLine());
        this.Usuario=generarUsuario();
        System.out.println("Digite la Especialidad del Doctor");
        this.Especialidad=leer.nextLine();
    }

    @Override
    public void MostrarDatos() {
         System.out.println("Nombre del Paciente: "+getNombre());
        System.out.println("C.I. del Paciente: "+getCi());
        System.out.println("Fecha de Nacimiento: "+getFechaNacimiento());
        System.out.println("Usuarios: "+this.Usuario);
        System.out.println("Especialidad: "+this.Especialidad);
    }
     public String generarUsuario() {
    String[] pNombre = getNombre().split(" ");
    String iniciales = "";    
    for (int i = 0; i < pNombre.length && i < 4; i++) {    
        if (!pNombre[i].isEmpty()) {
            iniciales += pNombre[i].substring(0, 1).toUpperCase();
        }
    }
    String[] pFecha = getFechaNacimiento().split("/");
    String an = "00";     
    if (pFecha.length >= 3) {
        an = pFecha[2];
    }
    String codfinal = iniciales + "-" + an;    
    return codfinal;
}

    public String getEspecialidad() {
        return Especialidad;
    }

    public void setEspecialidad(String Especialidad) {
        this.Especialidad = Especialidad;
    }

    public String getUsuario() {
        return Usuario;
    }

    public void setUsuario(String Usuario) {
        this.Usuario = Usuario;
    }
     

}
