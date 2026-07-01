public class Main {
    public static void main(String[] args) {
        // Forma tradicional
        System.out.println("--- Tradicional ---");
        for (int i = 0; i < 3; i++) {
            System.out.println("Índice: " + i);
        }

        // Forma abreviada moderna
        System.out.println("--- Abreviado ---");
        for (var i = 0; i < 3; i++) { // El compilador deduce automáticamente que 'i' es int
            System.out.println("Índice: " + i);
        }
    }
}