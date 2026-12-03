import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Hoja {
    private final Map<ReferenciaCelda, Celda> celdas = new HashMap<>();

    public void poner(String id, String contenido) {
        ReferenciaCelda referencia = ReferenciaCelda.de(id);
        if (contenido.isEmpty()) {
            celdas.remove(referencia);
        } else {
            celdas.put(referencia, new Celda(referencia, ContenidoCelda.de(contenido)));
        }
    }

    public String contenido(String id) {
        Celda celda = celdas.get(ReferenciaCelda.de(id));
        if (celda == null) return "";
        return celda.contenido().texto();
    }
    public int[] tamano() {
        int filas = 0, columnas = 0;
        for (ReferenciaCelda pos : celdas.keySet()) {
            filas = Math.max(filas, pos.fila());
            columnas = Math.max(columnas, pos.columna());
        }
        return new int[]{filas, columnas};
    }
    public void guardar(String ruta) throws IOException {
        int[] tam = tamano();
        List<String> lineas = new ArrayList<>();
        for (int fila = 1; fila <= tam[0]; fila++) {
            List<String> celdasFila = new ArrayList<>();
            for (int col = 1; col <= tam[1]; col++) {
                celdasFila.add(contenido(ReferenciaCelda.nombreColumna(col) + fila).replace(';', ','));
            }
            lineas.add(String.join(";", celdasFila).replaceAll(";+$", ""));
        }
        Files.write(Path.of(ruta), lineas);
    }

    public static Hoja cargar(String ruta) throws IOException {
        Hoja hoja = new Hoja();
        List<String> lineas = Files.readAllLines(Path.of(ruta));
        for (int fila = 0; fila < lineas.size(); fila++) {
            String[] columnas = lineas.get(fila).split(";", -1);
            for (int col = 0; col < columnas.length; col++) {
                String contenido = columnas[col];
                if (contenido.startsWith("=")) {
                    contenido = contenido.replace(',', ';');
                }
                String id = ReferenciaCelda.nombreColumna(col + 1) + (fila + 1);
                hoja.poner(id, contenido);
            }
        }
        return hoja;
    }
}
