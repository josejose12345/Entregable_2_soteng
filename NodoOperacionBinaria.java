class NodoOperacionBinaria extends Nodo {
    private final String operador;
    private final Nodo izquierdo;
    private final Nodo derecho;

    NodoOperacionBinaria(String operador, Nodo izquierdo, Nodo derecho) {
        this.operador = operador;
        this.izquierdo = izquierdo;
        this.derecho = derecho;
    }

    String operador() {
        return operador;
    }

    Nodo izquierdo() {
        return izquierdo;
    }

    Nodo derecho() {
        return derecho;
    }
}
