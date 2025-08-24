import java.util.HashMap;

public class trabalhandoHash {
    public static void main(String[] args) {
        HashMap<String, String> capitaisCidades = new HashMap<>();

        capitaisCidades.put("Brasil","Brasilia");
        capitaisCidades.put("Japão","Tóquio");
        capitaisCidades.put("Alemanha","Berlim");
        capitaisCidades.put("Itália","Roma");
        capitaisCidades.put("EUA","Washington");
        capitaisCidades.put("Espanha","Madrid");
        capitaisCidades.put("França","Paris");

        System.out.println(capitaisCidades.size());


    }
}