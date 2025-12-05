package maspons.max.dam.mp09.uf01.pr2.seguretat.model.repository;

import java.util.ArrayList;
import maspons.max.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedicaLog;

public class VisitaMedicaMemoryRepository {
	/*
	 * Repositorio en memoria para guardar los logs de visitas.
	 *
	 * Responsabilidad:
	 * - Mantener una lista en memoria de `VisitaMedicaLog` durante la ejecución.
	 * - Proveer métodos simples para añadir y recuperar los logs.
	 *
	 * Implementación:
	 * - Patrón Singleton para garantizar una única instancia y una única lista en memoria.
	 * - Usa `ArrayList` internamente.
	 *
	 * Notas / riesgos:
	 * - No es thread-safe: si se usa desde varios hilos hay que sincronizar accesos o usar una colección concurrente.
	 * - `getAll()` devuelve la referencia interna; código externo puede modificarla. Si se quiere proteger el estado,
	 *   cambiar a `return new ArrayList<>(usuariLog);` o `Collections.unmodifiableList(...)`.
	 *  Repo temp mem --> Perst  "VisitaMedicaLogJsonRepository" */

	// Constructor privado: inicializa la lista. Parte del patrón Singleton.
	private VisitaMedicaMemoryRepository() {
		usuariLog = new ArrayList<VisitaMedicaLog>();
	}

	public static VisitaMedicaMemoryRepository getInstance() {
		if (instance == null) {
			instance = new VisitaMedicaMemoryRepository();
		}
		return instance;
	}
	
	private static VisitaMedicaMemoryRepository instance = null; 
	// Lista interna que almacena los logs en memoria
	private ArrayList<VisitaMedicaLog> usuariLog = null;
	
	public void addUsuariLog(VisitaMedicaLog ul) {
		usuariLog.add(ul);
	}
	
	public ArrayList<VisitaMedicaLog> getAll() {
		return usuariLog;
	}
}