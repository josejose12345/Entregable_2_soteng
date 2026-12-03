class ContenidoTexto extends ContenidoCelda {
    private final String texto;

    ContenidoTexto(String texto) {
        this.texto = texto;
    }

    @Override
    String texto() {
        return texto;
    }
}
