Java
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Forma tradicional
        Map<String, String> dbConfigTradicional = new HashMap<>();
        dbConfigTradicional.put("user", "root");
        dbConfigTradicional.put("pass", "1234");

        // Forma abreviada
        Map<String, String> dbConfigAbreviado = Map.of("user", "root", "pass", "1234");

        System.out.println("Tradicional: " + dbConfigTradicional);
        System.out.println("Abreviado: " + dbConfigAbreviado);
    }
}