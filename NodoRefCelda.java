class NodoRefCelda extends Nodo {
    private final ReferenciaCelda celda;

    NodoRefCelda(ReferenciaCelda celda) {
        this.celda = celda;
    }

    ReferenciaCelda celda() {
        return celda;
    }
}
