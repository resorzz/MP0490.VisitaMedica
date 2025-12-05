package maspons.max.dam.mp09.uf01.pr2.seguretat.model.repository;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import com.google.gson.Gson;                   // GSON to read/write JSON
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter; // tema java21
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import maspons.max.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedicaLog;

public class VisitaMedicaLogJsonRepository {
    private static VisitaMedicaLogJsonRepository instance = null;
    private ArrayList<VisitaMedicaLog> usuariLog = null;
    private static final String FILE_PATH = "visitalog.json"; // root
    private Gson gson;

    private VisitaMedicaLogJsonRepository() {
        
        TypeAdapter<LocalDate> localDateAdapter = new TypeAdapter<LocalDate>() {
            
            // Defineix com escriure (Serialitzar) LocalDate a JSON
            @Override
            public void write(JsonWriter out, LocalDate value) throws IOException {
                if (value != null) {
                    out.value(value.format(DateTimeFormatter.ISO_LOCAL_DATE)); 
                } else {
                    out.nullValue();
                }
            }

            // Defineix com llegir (Deserialitzar) LocalDate des de JSON
            @Override
            public LocalDate read(JsonReader in) throws IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                return LocalDate.parse(in.nextString(), DateTimeFormatter.ISO_LOCAL_DATE);
            }
        };

        gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDate.class, localDateAdapter) 
                .create();

        usuariLog = loadFromFile();
    }

    public static VisitaMedicaLogJsonRepository getInstance() { // crear instancia unica
        if (instance == null) {
            instance = new VisitaMedicaLogJsonRepository();
        }
        return instance;
    }

    public void addUsuariLog(VisitaMedicaLog ul) { // Recibe un objeto VisitaMedicaLog y lo añade a saveToFile
        usuariLog.add(ul);
        saveToFile();
    }

    public ArrayList<VisitaMedicaLog> getAll() {
        return usuariLog;
    }

    private void saveToFile() {  // gson para encode el array de VisiTaMedicaLog a JSON
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            gson.toJson(usuariLog, writer);
        } catch (IOException e) {
            System.err.println("Error al guardar los datos: " + e.getMessage());
        }
    }

    private ArrayList<VisitaMedicaLog> loadFromFile() {
        ArrayList<VisitaMedicaLog> loadedList = null;
        try {
            Path path = Path.of(FILE_PATH);
            if (Files.exists(path)) {
                FileReader reader = new FileReader(FILE_PATH);
                Type listType = new TypeToken<ArrayList<VisitaMedicaLog>>() {}.getType();
                loadedList = gson.fromJson(reader, listType);
            } else {
                loadedList = new ArrayList<VisitaMedicaLog>();
            }
        } catch (IOException e) {
            return new ArrayList<>();
        }
        return loadedList;
    }
}