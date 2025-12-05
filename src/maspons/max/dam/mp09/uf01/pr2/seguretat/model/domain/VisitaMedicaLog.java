package maspons.max.dam.mp09.uf01.pr2.seguretat.model.domain;

public class VisitaMedicaLog {      // Estructura del log de les visitas medicas
    
    private String algoritme;
    private String accio; // Ejemplo: "ENC" (Encriptar) o "DESENC" (Desencriptar)
    private VisitaMedica visita; // El objeto visita guardado

    public VisitaMedicaLog() {}
    
    public VisitaMedicaLog(String algoritme, String accio, VisitaMedica visita) {
        this.algoritme = algoritme;
        this.accio = accio;
        this.visita = visita;
    }

    public String getAlgoritme() { return algoritme; }
    public void setAlgoritme(String algoritme) { this.algoritme = algoritme; }

    public String getAccio() { return accio; }
    public void setAccio(String accio) { this.accio = accio; }

    public VisitaMedica getVisita() { return visita; } // datos usuari / visita qsigui
    public void setVisita(VisitaMedica visita) { this.visita = visita; }

    @Override
    public String toString() {
        System.out.println("");
        return "Log [Algoritmo=" + algoritme + ", Accion=" + accio + ", Datos=" + visita + "]";
    }
}