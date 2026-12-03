abstract class ContenidoCelda {

    abstract String texto();

    static ContenidoCelda de(String texto) {
        if (texto.startsWith("=")) return new ContenidoFormula(texto);
        if (texto.matches("-?\\d+(\\.\\d+)?")) return new ContenidoNumero(texto);
        return new ContenidoTexto(texto);
    }
}
