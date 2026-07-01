import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        Optional<String> opcion = Optional.ofNullable(null);

        // Forma tradicional
        System.out.println("--- Tradicional ---");
        if (opcion.isPresent()) {
            System.out.println("Encontrado: " + opcion.get());
        } else {
            System.out.println("El contenedor está vacío");
        }

        // Forma abreviada moderna (Java 9+)
        System.out.println("--- Abreviado ---");
        opcion.ifPresentOrElse(
            valor -> System.out.println("Encontrado: " + valor),
            () -> System.out.println("El contenedor está vacío")
        );
    }
}