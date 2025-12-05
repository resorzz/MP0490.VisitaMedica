package maspons.max.dam.mp09.uf01.pr2.seguretat.controller;

import java.util.ArrayList;

import maspons.max.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedica;
import maspons.max.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedicaLog;
import maspons.max.dam.mp09.uf01.pr2.seguretat.model.repository.VisitaMedicaLogJsonRepository; 
import maspons.max.dam.mp09.uf01.pr2.seguretat.model.service.VisitaMedicaService;
import maspons.max.dam.mp09.uf01.pr2.seguretat.view.VisitaMedicaConsoleView;

public class VisitaMedicaController {

    private VisitaMedicaConsoleView visitaView = VisitaMedicaConsoleView.getInstance();
    private VisitaMedicaService visitaService = VisitaMedicaService.getInstance();
    private VisitaMedicaLogJsonRepository logRepository = VisitaMedicaLogJsonRepository.getInstance();
 
    public void inici() {
        do {
            VisitaMedica visita = visitaView.getVisita(); // pide visita
            
            if (visita != null) { // si visita es valida encripta si no (null) volvemos a preguntar o salimos
                aplicaSeguretatMD5(visita);
                aplicaSeguretatSHA256(visita);
                
                VisitaMedica visitaEncriptadaAES = aplicaSeguretatAES(visita);
                if (visitaEncriptadaAES != null) {
                    desencriptaSeguretatAES(visitaEncriptadaAES);
                }

                // Mostrar todos los logs acumulados
                ArrayList<VisitaMedicaLog> logs = logRepository.getAll();
                visitaView.mostrarLogs(logs);
            }

        } while (visitaView.demanarMesDades());
    }

    private void aplicaSeguretatMD5(VisitaMedica visita) {
        try {
            visitaView.showMessage("--- ENCRIPTACION MD5 ---", false);
            // El servicio clona la visita, no modifica la original visualmente aquí
            VisitaMedica visitaEnc = visitaService.getVisitaEncriptadaMD5(visita);
            
            visitaView.showVisita(visitaEnc);
            persisteixLog(visitaEnc, "MD5", "ENC");
        } catch (Exception ex) {
            visitaView.showMessage("Error MD5: " + ex.getMessage(), true);
        }
    }

    private void aplicaSeguretatSHA256(VisitaMedica visita) {
        try {
            visitaView.showMessage("--- ENCRIPTACION SHA256 ---", false);
            VisitaMedica visitaEnc = visitaService.getVisitaEncriptadaSHA256(visita);
            
            visitaView.showVisita(visitaEnc);
            persisteixLog(visitaEnc, "SHA256", "ENC");
        } catch (Exception ex) {
            visitaView.showMessage("Error SHA256: " + ex.getMessage(), true);
        }
    }

    private VisitaMedica aplicaSeguretatAES(VisitaMedica visita) {
        VisitaMedica visitaEnc = null;
        try {
            visitaView.showMessage("--- ENCRIPTACION AES ---", false);
            visitaEnc = visitaService.getVisitaEncriptadaAES(visita);
            
            visitaView.showVisita(visitaEnc);
            persisteixLog(visitaEnc, "AES", "ENC");
        } catch (Exception ex) {
            visitaView.showMessage("Error AES: " + ex.getMessage(), true);
        }
        return visitaEnc;
    }

    private void desencriptaSeguretatAES(VisitaMedica visitaEncriptada) {
        try {
            visitaView.showMessage("--- DESENCRIPTACIÓN AES (Recuperando original) ---", false);
            VisitaMedica visitaOriginal = visitaService.getVisitaDesencriptadaAES(visitaEncriptada);
            
            visitaView.showVisita(visitaOriginal);
            persisteixLog(visitaOriginal, "AES", "DESENC");
        } catch (Exception ex) {
            visitaView.showMessage("Error Desencriptando AES: " + ex.getMessage(), true);
        }
    }

    // Método auxiliar para guardar en el repositorio
    private void persisteixLog(VisitaMedica visita, String algoritme, String accio) {
        // Creamos el objeto Log
        VisitaMedicaLog log = new VisitaMedicaLog(algoritme, accio, visita);
        // Lo guardamos en el repositorio (JSON o Memoria)
        logRepository.addUsuariLog(log);
    }
}