package maspons.max.dam.mp09.uf01.pr2.app;

import maspons.max.dam.mp09.uf01.pr2.seguretat.controller.VisitaMedicaController;

public class Main {
    public static void main(String[] args) {
        try {
            // Arrancamos el controlador de la Visita Médica
            VisitaMedicaController controller = new VisitaMedicaController();
            controller.inici();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}