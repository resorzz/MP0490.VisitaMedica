package maspons.max.dam.mp09.uf01.pr2.seguretat.view;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

import maspons.max.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedica;
import maspons.max.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedicaLog;

public class VisitaMedicaConsoleView {

    private static VisitaMedicaConsoleView instance = null;
    private Scanner scanner;

    private VisitaMedicaConsoleView() {
        this.scanner = new Scanner(System.in);
    }

    public static VisitaMedicaConsoleView getInstance() {
        if (instance == null) {
            instance = new VisitaMedicaConsoleView();
        }
        return instance;
    }

    // Método principal para pedir datos al usuario
    public VisitaMedica getVisita() {
        VisitaMedica visita = new VisitaMedica();

        try {
            showMessage("--- NUEVA VISITA MEDICA ---\n", false);

            showMessage("Introduce ID Visita (nº): ", false);
            visita.setIdVisita(Integer.parseInt(scanner.nextLine()));

            showMessage("Nombre del Paciente: ", false);
            visita.setNomPacient(scanner.nextLine());

            showMessage("Nombre del Dr/a: ", false);
            visita.setNomMetge(scanner.nextLine());

            showMessage("Diagnóstico: ", false);
            visita.setDiagnostic(scanner.nextLine());

            showMessage("Fecha (formato AAAA-MM-DD, ej: 2025-12-05): ", false);
            String fechaStr = scanner.nextLine();
            visita.setData(LocalDate.parse(fechaStr)); // Convierte String a LocalDate

        } catch (NumberFormatException e) {
            showMessage("El ID ha de ser un numero.", true);
            return null; // Retornamos null para que el controlador sepa que falló
        } catch (DateTimeParseException e) {
            showMessage("Formato de fecha incorrecto. Usa AAAA-MM-DD", true);
            return null;
        } catch (Exception e) {
            showMessage("Error al leer datos: " + e.getMessage(), true);
            return null;
        }
        return visita;
    }

    public void showVisita(VisitaMedica visita) {
        if (visita != null) {
            showMessage(visita.toString(), false);
        } else {
            showMessage("La visita está vacía o es nula.", true);
        }
    }

    public void showMessage(String message, boolean isError) {
        if (!isError) {
            System.out.print(message);
        } else {
            System.err.println("x" + message);
        }
    }

    public boolean demanarMesDades() {
        showMessage("¿Quieres introducir otra visita? (s/n): ", false);
        try {
            String respuesta = scanner.nextLine().trim().toLowerCase();
            return respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("yes") || respuesta.equals("true");
        } catch (Exception e) {
            return false;
        }
    }
    public void mostrarLogs(ArrayList<VisitaMedicaLog> logs) {
        showMessage("\n ==== HISTORIAL DE ENCRIPTACIONES ====", false);
        if (logs != null && !logs.isEmpty()) {
            for (VisitaMedicaLog log : logs) {
                showMessage(log.toString(), false);
            }
        } else {
            showMessage("No hay logs registrados aún.", false);
        }
        showMessage("====================================\n", false);
    }
}