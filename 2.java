public class Main {
    public static void main(String[] args) {
        String textoConEspacios = "   Hola Mundo   ";

        // Forma tradicional
        String limpioTradicional = textoConEspacios.trim();

        // Forma abreviada moderna (Java 11+)
        String limpioModerno = textoConEspacios.strip();

        System.out.println("Tradicional: '" + limpioTradicional + "'");
        System.out.println("Moderno: '" + limpioModerno + "'");
    }
}