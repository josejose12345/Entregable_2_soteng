import java.util.List;

class NodoFuncion extends Nodo {
    private final String nombreFuncion;
    private final List<Nodo> argumentos;

    NodoFuncion(String nombreFuncion, List<Nodo> argumentos) {
        this.nombreFuncion = nombreFuncion;
        this.argumentos = argumentos;
    }

    String nombreFuncion() {
        return nombreFuncion;
    }

    List<Nodo> argumentos() {
        return argumentos;
    }
}
