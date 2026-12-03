record ReferenciaCelda(int columna, int fila) {

    static ReferenciaCelda de(String id) {
        id = id.toUpperCase();
        if (!id.matches("[A-Z]+[1-9]\\d*")) throw new IllegalArgumentException("Celda invalida: " + id);
        int i = 0, columna = 0;
        while (Character.isLetter(id.charAt(i))) {
            columna = columna * 26 + (id.charAt(i) - 'A' + 1);
            i++;
        }
        return new ReferenciaCelda(columna, Integer.parseInt(id.substring(i)));
    }

    static String nombreColumna(int columna) {
        if (columna == 0) return "";
        return nombreColumna((columna - 1) / 26) + (char) ('A' + (columna - 1) % 26);
    }

    @Override
    public String toString() {
        return nombreColumna(columna) + fila;
    }
}
