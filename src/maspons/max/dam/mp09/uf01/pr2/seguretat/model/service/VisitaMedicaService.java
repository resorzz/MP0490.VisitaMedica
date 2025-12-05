package maspons.max.dam.mp09.uf01.pr2.seguretat.model.service;

import maspons.max.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedica;

public class VisitaMedicaService {

    private static VisitaMedicaService instance = null;

    private VisitaMedicaService() {
    }

    public static VisitaMedicaService getInstance() { // validacio 
        if (instance == null) {
            instance = new VisitaMedicaService();
        }
        return instance;
    }

    // --- ENCRIPTACIÓN MD5 ---
    public VisitaMedica getVisitaEncriptadaMD5(VisitaMedica visita) {
        VisitaMedica visitaFinal = null;
        // Si la validación falla, retornamos null en lugar de lanzar excepción
        if (!validaVisita(visita)) return null;

        MD5SecurityService md5 = new MD5SecurityService();
        visitaFinal = clonaVisita(visita);

        visitaFinal.setNomPacient(md5.encripta(visita.getNomPacient()));
        visitaFinal.setDiagnostic(md5.encripta(visita.getDiagnostic()));
        
        return visitaFinal;
    }

    // --- ENCRIPTACIÓN SHA256 ---
    public VisitaMedica getVisitaEncriptadaSHA256(VisitaMedica visita) {
        VisitaMedica visitaFinal = null;
        if (!validaVisita(visita)) return null;

        SHA256SecurityService sha256 = new SHA256SecurityService();
        visitaFinal = clonaVisita(visita);

        visitaFinal.setNomPacient(sha256.encripta(visita.getNomPacient()));
        visitaFinal.setDiagnostic(sha256.encripta(visita.getDiagnostic()));
        
        return visitaFinal;
    }

    // --- ENCRIPTACIÓN AES ---
    public VisitaMedica getVisitaEncriptadaAES(VisitaMedica visita) {
        VisitaMedica visitaFinal = null;
        if (!validaVisita(visita)) return null;

        AESSecurityService aes = new AESSecurityService();
        visitaFinal = clonaVisita(visita);

        visitaFinal.setNomPacient(aes.encripta(visita.getNomPacient()));
        visitaFinal.setDiagnostic(aes.encripta(visita.getDiagnostic()));
        
        return visitaFinal;
    }

    // --- DESENCRIPTACIÓN AES ---
    public VisitaMedica getVisitaDesencriptadaAES(VisitaMedica visitaEncriptada) {
        VisitaMedica visitaFinal = null;
 
        AESSecurityService aes = new AESSecurityService();
        visitaFinal = clonaVisita(visitaEncriptada);

        visitaFinal.setNomPacient(aes.desencripta(visitaEncriptada.getNomPacient()));
        visitaFinal.setDiagnostic(aes.desencripta(visitaEncriptada.getDiagnostic()));
        
        return visitaFinal;
    }

    // VAlidacion datos visita
    private boolean validaVisita(VisitaMedica visita) {
        if (visita == null) return false;
        if (visita.getNomPacient() == null || visita.getNomPacient().trim().isEmpty()) return false;
        if (visita.getNomMetge() == null || visita.getNomMetge().trim().isEmpty()) return false;
        if (visita.getDiagnostic() == null || visita.getDiagnostic().trim().isEmpty()) return false;
        if (visita.getData() == null) return false;
        return true;
    }
    
    private VisitaMedica clonaVisita(VisitaMedica original) {
        return new VisitaMedica(original.getIdVisita(), original.getNomPacient(), original.getNomMetge(), original.getData(), original.getDiagnostic());
    }
}