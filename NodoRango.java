class NodoRango extends Nodo {
    private final ReferenciaCelda inicio;
    private final ReferenciaCelda fin;

    NodoRango(ReferenciaCelda inicio, ReferenciaCelda fin) {
        this.inicio = inicio;
        this.fin = fin;
    }

    ReferenciaCelda inicio() {
        return inicio;
    }

    ReferenciaCelda fin() {
        return fin;
    }

    String rango() {
        return inicio + ":" + fin;
    }
}
