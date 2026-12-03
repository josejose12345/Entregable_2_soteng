import java.nio.file.*;

public class Tests {
    static int fallos;

    static void eq(String nombre, Object esperado, Object obtenido) {
        if (esperado.equals(obtenido)) {
            System.out.println("OK    " + nombre);
        } else {
            fallos++;
            System.out.println("FALLO " + nombre + ": " + obtenido);
        }
    }

    static boolean falla(Runnable r) {
        try {
            r.run();
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    public static void main(String[] args) throws Exception {
        Hoja h = new Hoja();
        h.poner("A1", "=C1+C2");
        h.poner("b1", "4");
        h.poner("C3", "TOTAL");
        eq("ver formula sin evaluar", "=C1+C2", h.contenido("A1"));
        eq("minuscula", "4", h.contenido("B1"));
        eq("celda vacia", "", h.contenido("Z9"));
        h.poner("B1", "");
        eq("borrar celda", "", h.contenido("B1"));
        eq("celda invalida", true, falla(() -> h.poner("1A", "x")));
        eq("celda A0 invalida", true, falla(() -> h.contenido("A0")));
        eq("tipo texto", true, ContenidoCelda.de("hola") instanceof ContenidoTexto);
        eq("tipo numero", true, ContenidoCelda.de("-3.5") instanceof ContenidoNumero);
        eq("tipo formula", true, ContenidoCelda.de("=A1+1") instanceof ContenidoFormula);
        eq("celda guarda su referencia", "B2", new Celda(ReferenciaCelda.de("b2"), ContenidoCelda.de("1")).referencia().toString());
        eq("columna AA", "AA1", ReferenciaCelda.de("AA1").toString());

        Path t = Files.createTempFile("hoja", ".s2v");
        Files.writeString(t, "=C1+C2;4;1\n;;2\n;TOTAL;=A1+B1\n");
        Hoja e = Hoja.cargar(t.toString());
        eq("cargar", "=A1+B1", e.contenido("C3"));
        Path t2 = Files.createTempFile("hoja", ".s2v");
        e.guardar(t2.toString());
        eq("guardar = original", Files.readString(t), Files.readString(t2));

        e.poner("D1", "=SUMA(A1;B1)");
        e.guardar(t2.toString());
        eq("formula usa ',' en archivo", true, Files.readString(t2).contains("=SUMA(A1,B1)"));
        eq("recargar", "=SUMA(A1;B1)", Hoja.cargar(t2.toString()).contenido("D1"));

        System.out.println(fallos == 0 ? "\nTODAS LAS PRUEBAS PASARON" : "\nFALLARON " + fallos);
        System.exit(fallos == 0 ? 0 : 1);
    }
}
