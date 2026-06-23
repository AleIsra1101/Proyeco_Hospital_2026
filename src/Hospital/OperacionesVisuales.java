/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hospital;

import java.util.List;      
import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class OperacionesVisuales {
    public static List<Persona> listaPacientes = new ArrayList<>();

    public static int fichasMedicinaGeneral = 5;
    public static int fichasPediatria = 5;
    public static int fichasCardiologia = 5;
    public static int fichasTraumatologia = 5;
    public static int fichasGinecologia = 5;
    

    // 2. EL MÉTODO POLIMÓRFICO:
    public static void registrarPersona(Persona per) {
        listaPacientes.add(per);           
        per.MostrarDatos(); 
    }
    
    public static Persona verificarLogin(String usuarioIngresado, String ciIngresado) {
        if(!listaPacientes.isEmpty()){
            for (Persona p : listaPacientes) {                    
                if (p instanceof Paciente) {
                    Paciente pac = (Paciente) p;
                    if (pac.getUsuario().equals(usuarioIngresado) && pac.getCi().equals(ciIngresado)) {
                        return pac; 
                    }
                } 
                else if (p instanceof Doctor) {
                    Doctor doc = (Doctor) p;
                    if (doc.getUsuario().equals(usuarioIngresado) && doc.getCi().equals(ciIngresado)) {
                        return doc; 
                    }
                }
            }
        } else {
            System.out.println("No existen Registros");
        }
        return null; 
    }
    
    public static int asignarFichaPorEspecialidad(String ciPaciente, String especialidad, String horario) {
        Paciente pacEncontrado = null;

        // 1. VALIDACIÓN: Verificar si existe al menos un doctor registrado en esta especialidad
        boolean existeDoctorEnArea = false;
        for (Persona p : listaPacientes) {
            if (p instanceof Doctor) {
                Doctor doc = (Doctor) p;
                if (doc.getEspecialidad().equalsIgnoreCase(especialidad)) {
                    existeDoctorEnArea = true;
                    break; 
                }
            }
        }

        if (!existeDoctorEnArea) {
            return -2; // Falta de personal médico
        }

        // 2. Buscar al paciente por su C.I.
        for (Persona p : listaPacientes) {
            if (p.getCi().equals(ciPaciente) && p instanceof Paciente) {
                pacEncontrado = (Paciente) p;
                break;
            }
        }

        if (pacEncontrado == null) {
            return 0; // Paciente no registrado
        }

        // 3. Evaluar y restar los contadores de fichas globales
        switch (especialidad) {
            case "Medicina General":
                if (fichasMedicinaGeneral <= 0) return -1;
                fichasMedicinaGeneral--;
                break;
                
            case "Pediatria":
                if (fichasPediatria <= 0) return -1;
                fichasPediatria--;
                break;
                
            case "Cardiologia":
                if (fichasCardiologia <= 0) return -1;
                fichasCardiologia--;
                break;
                
            case "Traumatologia":
                if (fichasTraumatologia <= 0) return -1;
                fichasTraumatologia--;
                break;
                
            case "Ginecologia":
                if (fichasGinecologia <= 0) return -1;
                fichasGinecologia--;
                break;
                
            default:
                return 0;
        }

        // 4. Guardar los datos en el ArrayList del Paciente usando tu set modificado
        String informacionCita = especialidad + " [Horario: " + horario + "]";
        pacEncontrado.setEspecialidadAsignada(informacionCita); 
        
        return 1; // Exitoso
    }
    
    public static Persona buscarPersonaPorCi(String ci) {
        for (Persona p : listaPacientes) {
            if (p.getCi().equals(ci)) {
                return p;
            }
        }
        return null;
    }
    
    public static int obtenerFichasDisponibles(String especialidad) {
        switch (especialidad) {
            case "Medicina General": return fichasMedicinaGeneral;
            case "Pediatria": return fichasPediatria;
            case "Cardiologia": return fichasCardiologia;
            case "Traumatologia": return fichasTraumatologia;
            case "Ginecologia": return fichasGinecologia;
            default: return 0;
        }
    }

    // =================================================================
    // MÉTODO NUEVO 1: Obtener reporte global de citas tomadas
    // =================================================================
    public static String obtenerReportePacientesCitados() {
        String reporte = "--- REPORTES DE CITAS PROGRAMADAS ---\n\n";
        boolean hayCitados = false;
        
        for (Persona p : listaPacientes) {
            if (p instanceof Paciente) {
                Paciente pac = (Paciente) p;
                // Revisamos si la lista interna de especialidades tiene elementos
                if (pac.getEspecialidadAsignada() != null && !pac.getEspecialidadAsignada().isEmpty()) {
                    for (String cita : pac.getEspecialidadAsignada()) {
                        reporte += "Paciente: " + pac.getNombre() + " (C.I: " + pac.getCi() + ")\n";
                        reporte += "Cita: " + cita + "\n";
                        reporte += "-----------------------------------------\n";
                        hayCitados = true;
                    }
                }
            }
        }
        
        if (!hayCitados) {
            return "No hay pacientes con fichas asignadas en esta sesión.";
        }
        return reporte;
    }

    // =================================================================
    // MÉTODO NUEVO 2: Cuantificar registros polimórficos en la RAM
    // =================================================================
    public static String obtenerEstadisticasHospital() {
        int contadorPacientes = 0;
        int contadorDoctores = 0;

        for (Persona p : listaPacientes) {
            if (p instanceof Paciente) {
                contadorPacientes++;
            } else if (p instanceof Doctor) {
                contadorDoctores++;
            }
        }

        return "--- ESTADÍSTICAS DEL SISTEMA (Ejecución Actual) ---\n\n"
                + "• Total de Pacientes en el sistema: " + contadorPacientes + "\n"
                + "• Total de Doctores activos: " + contadorDoctores + "\n"
                + "--------------------------------------------------\n"
                + "• Total de Personas registradas en RAM: " + (contadorPacientes + contadorDoctores);
    }
}