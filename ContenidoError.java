class ContenidoError extends ContenidoCelda {
    private final String mensaje;

    ContenidoError(String mensaje) {
        this.mensaje = mensaje;
    }

    String mensaje() {
        return mensaje;
    }

    @Override
    String texto() {
        return mensaje;
    }
}
