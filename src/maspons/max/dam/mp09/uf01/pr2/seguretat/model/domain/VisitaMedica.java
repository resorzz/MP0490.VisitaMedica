package maspons.max.dam.mp09.uf01.pr2.seguretat.model.domain;

import java.time.LocalDate;

public class VisitaMedica {

    private int idVisita;
    private String nomPacient;
    private String nomMetge;
    private LocalDate data;
    private String diagnostic;

    // Constructor vacío
    public VisitaMedica() {}

    // Constructor completo (necessari per a la clonació en el Servei)
    public VisitaMedica(int idVisita, String nomPacient, String nomMetge, LocalDate data, String diagnostic) {
        this.idVisita = idVisita;
        this.nomPacient = nomPacient;
        this.nomMetge = nomMetge;
        this.data = data;
        this.diagnostic = diagnostic;
    }

    // --- Getters y Setas --- leer modificiar

    public int getIdVisita() { return idVisita; }
    public void setIdVisita(int idVisita) { this.idVisita = idVisita; }

    public String getNomPacient() { return nomPacient; }
    public void setNomPacient(String nomPacient) { this.nomPacient = nomPacient; }

    public String getNomMetge() { return nomMetge; }
    public void setNomMetge(String nomMetge) { this.nomMetge = nomMetge; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public String getDiagnostic() { return diagnostic; }
    public void setDiagnostic(String diagnostic) { this.diagnostic = diagnostic; }

    /**
     * Representación de la visita en formato legible para consola/logs.
     * No se usa para persistencia: la serialización a JSON la gestiona Gson.
     */
    @Override
    public String toString() {
        return "Visita [ID=" + idVisita + 
               ", Pacient=" + nomPacient + 
               ", Metge=" + nomMetge + 
               ", Data=" + data + 
               ", Diagnòstic=" + diagnostic + "]";
    }
}