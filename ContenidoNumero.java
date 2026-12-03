class ContenidoNumero extends ContenidoCelda {
    private final String texto;
    private final double valor;

    ContenidoNumero(String texto) {
        this.texto = texto;
        this.valor = Double.parseDouble(texto);
    }

    double valor() {
        return valor;
    }

    @Override
    String texto() {
        return texto;
    }
}
