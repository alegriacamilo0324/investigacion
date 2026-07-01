import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(1, 2, 3);

        // Forma tradicional larga en Streams
        List<Integer> duplicadosPrevia = numeros.stream()
                                                .map(n -> n * 2)
                                                .collect(Collectors.toList());

        // Forma abreviada moderna (Java 16+)
        List<Integer> duplicadosModerna = numeros.stream()
                                                 .map(n -> n * 2)
                                                 .toList();

        System.out.println("Tradicional: " + duplicadosPrevia);
        System.out.println("Moderna: " + duplicadosModerna);
    }
}