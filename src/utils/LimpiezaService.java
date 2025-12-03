package utils;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import exceptions.ProductoDuplicadoException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Collectors;
import models.*;


public class LimpiezaService {
    
    private final List<Producto> productos = new ArrayList<>();
    private static final String ARCHIVO = "productos.json";
    private final Gson gson;

    public LimpiezaService() {
        GsonBuilder gb = new GsonBuilder();
        gb.registerTypeAdapter(Producto.class, new ProductoTypeAdapter());
        gb.registerTypeAdapter(LocalDate.class, (JsonSerializer<LocalDate>) (src, t, ctx) ->
                new JsonPrimitive(src.format(DateTimeFormatter.ISO_LOCAL_DATE)));
        gb.registerTypeAdapter(LocalDate.class, (JsonDeserializer<LocalDate>) (json, t, ctx) ->
                LocalDate.parse(json.getAsString()));
        gb.setPrettyPrinting();
        gson = gb.create();
        cargarDesdeJSON();
    }

    public void agregar(Producto p) throws ProductoDuplicadoException {
        if (productos.contains(p)) {
            throw new ProductoDuplicadoException("Ya existe un producto con mismo nombre, concentración y vencimiento");
        }
        productos.add(p);
        guardarEnJSON();
    }

    public void modificar(Producto viejo, Producto nuevo) throws ProductoDuplicadoException {
        if (!viejo.equals(nuevo) && productos.contains(nuevo)) {
            throw new ProductoDuplicadoException("Producto duplicado");
        }
        
        int idx = productos.indexOf(viejo);
        if (idx == -1) {
            throw new IllegalArgumentException("No se encontró el producto a modificar");
        }
        
        productos.set(idx, nuevo);
        guardarEnJSON();
    }

    public void eliminar(Producto p) {
        productos.removeIf(pr -> pr.equals(p));
        guardarEnJSON();
    }

    public List<Producto> getTodos() {
        return Collections.unmodifiableList(productos);
    }

    public List<Producto> getProximosAVencer() {
        return productos.stream()
                .filter(Producto::estaProximoAVencer)
                .sorted(Comparator.comparing(Producto::getVencimiento))
                .collect(Collectors.toList());
    }

    public void exportarProximosAVencer() throws IOException {
        try (FileWriter w = new FileWriter("proximos_vencer.json")) {
            JsonArray arr = new JsonArray();
            for (Producto p : getProximosAVencer()) {
                JsonObject obj = gson.toJsonTree(p).getAsJsonObject();
                obj.addProperty("tipo", p.getTipo());
                arr.add(obj);
            }
            gson.toJson(arr, w);
        }
    }

    private void guardarEnJSON() {
        try (FileWriter w = new FileWriter(ARCHIVO)) {
            JsonArray arr = new JsonArray();
            for (Producto p : productos) {
                JsonObject obj = gson.toJsonTree(p).getAsJsonObject();
                obj.addProperty("tipo", p.getTipo());
                arr.add(obj);
            }
            gson.toJson(arr, w);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void cargarDesdeJSON() {
        if (!Files.exists(Paths.get(ARCHIVO))) return;
        try (FileReader r = new FileReader(ARCHIVO)) {
            JsonArray arr = gson.fromJson(r, JsonArray.class);
            if (arr != null) {
                for (JsonElement e : arr) {
                    productos.add(gson.fromJson(e, Producto.class));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static class ProductoTypeAdapter implements JsonDeserializer<Producto> {
        @Override
        public Producto deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            JsonObject o = json.getAsJsonObject();
            String tipo = o.has("tipo") ? o.get("tipo").getAsString() : "Químico";
            return switch (tipo) {
                case "Químico" -> context.deserialize(json, Quimico.class);
                case "Ecológico" -> context.deserialize(json, Ecologico.class);
                default -> context.deserialize(json, Quimico.class);
            };
        }
        
    }
    
    
    
}
