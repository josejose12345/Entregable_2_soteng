class ContenidoFormula extends ContenidoCelda {
    private final String formula;

    ContenidoFormula(String formula) {
        this.formula = formula;
    }

    String formula() {
        return formula;
    }

    @Override
    String texto() {
        return formula;
    }
}
