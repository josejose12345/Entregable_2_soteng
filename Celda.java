class Celda {
    private final ReferenciaCelda referencia;
    private final ContenidoCelda contenido;

    Celda(ReferenciaCelda referencia, ContenidoCelda contenido) {
        this.referencia = referencia;
        this.contenido = contenido;
    }

    ReferenciaCelda referencia() {
        return referencia;
    }

    ContenidoCelda contenido() {
        return contenido;
    }
}
