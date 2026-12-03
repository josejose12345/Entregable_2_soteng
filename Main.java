import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Hoja hoja = new Hoja();
        System.out.println("Comandos: poner <celda> <contenido> | ver <celda> | cargar <archivo> | guardar <archivo> | nueva | salir");
        while (true) {
            System.out.print("> ");
            if (!entrada.hasNextLine()) return;
            String[] partes = entrada.nextLine().trim().split("\\s+", 3);
            try {
                switch (partes[0].toLowerCase()) {
                    case "salir" -> { return; }
                    case "nueva" -> hoja = new Hoja();
                    case "poner" -> hoja.poner(partes[1], partes.length > 2 ? partes[2] : "");
                    case "ver" -> System.out.println(hoja.contenido(partes[1]));
                    case "cargar" -> hoja = Hoja.cargar(partes[1]);
                    case "guardar" -> hoja.guardar(partes[1]);
                    default -> System.out.println("Comando desconocido");
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Faltan argumentos");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
