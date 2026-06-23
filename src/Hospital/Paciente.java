package Hospital;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Paciente extends Persona {
    private String NhistoriaClinica;
    private String Usuario;
    private String Tseguro;
    
    private ArrayList<String> especialidadAsignada ;
    
    Scanner leer = new Scanner(System.in);

    public Paciente() {
    }

    public Paciente(String nombre, String ci, String fechaNacimiento, String nhistoriaClinica, String tSeguro) {
        // 1. Primero le asignamos los datos heredados a la Persona
        setNombre(nombre);
        setCi(ci);
        setFechaNacimiento(fechaNacimiento);
        
        // 2. Asignamos las variables de Paciente
        this.NhistoriaClinica = nhistoriaClinica;
        this.Tseguro = tSeguro;
        
        // 3. Generamos el código de usuario
        this.Usuario = generarCodigo();
        this.especialidadAsignada=new ArrayList<>();
    }

    @Override
    public void RegistrarDatos() {
        System.out.println("Digite el Nombre Completo del Paciente");
        setNombre(leer.nextLine());
        System.out.println("Digite el C.I. del Paciente");
        setCi(leer.nextLine());
        System.out.println("Digite la fecha de Nacimiento de la persona dd/mm/aaaa");
        setFechaNacimiento(leer.nextLine());
        System.out.println("Digite el tipo de seguro CONTRIBUTIVO/SUBSIDIADO/VOLUNTARIO");
        this.Tseguro = leer.nextLine();
        this.Usuario = (generarCodigo());
        System.out.println("Digite el numero de historia clinica");
        this.NhistoriaClinica = leer.nextLine();
    }

    @Override
    public void MostrarDatos() {
        System.out.println("Nombre del Paciente: " + getNombre());
        System.out.println("C.I. del Paciente: " + getCi());
        System.out.println("Fecha de Nacimiento: " + getFechaNacimiento());
        System.out.println("Usuarios: " + this.Usuario);
        System.out.println("Nro de Historia Clinica: " + this.NhistoriaClinica);
        // Agregamos esto para ver qué ficha tiene asignada en consola
        System.out.println("Especialidad Asignada: " + this.especialidadAsignada); 
    }
    
    public String generarCodigo() {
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

    public ArrayList<String> getEspecialidadAsignada() {
        return especialidadAsignada;
    }

    public void setEspecialidadAsignada(String nuevaCita) { 
    this.especialidadAsignada.add(nuevaCita);
}




    public String getNhistoriaClinica() {
        return NhistoriaClinica;
    }

    public void setNhistoriaClinica(String NhistoriaClinica) {
        this.NhistoriaClinica = NhistoriaClinica;
    }

    public String getUsuario() {
        return Usuario;
    }

    public void setUsuario(String Usuario) {
        this.Usuario = Usuario;
    }

    public String getTseguro() {
        return Tseguro;
    }

    public void setTseguro(String Tseguro) {
        this.Tseguro = Tseguro;
    }
}