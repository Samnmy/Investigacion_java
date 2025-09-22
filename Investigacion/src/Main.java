import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        System.out.println("=".repeat(30));
        System.out.println("RETO #1");
        System.out.println("=".repeat(30));

        int[] numeros = {3, 7, 8, 69, 73};
        System.out.println("Array original: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }

        System.out.println("Primer número: " + numeros[0]);
        System.out.println("Ultimo número: " + numeros[numeros.length - 1]);

        numeros[2] = 777;
        System.out.println("El numero en la posicion 2 fue cambiado a: " + numeros[2]);

        System.out.println("Array despes del cambio: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }

        System.out.println("=".repeat(30));
        System.out.println("RETO #2");
        System.out.println("=".repeat(30));

        ArrayList<String> mochila = new ArrayList<>();

        mochila.add("Espada");
        mochila.add("Mapa");
        mochila.add("Pocion");

        System.out.println("Mochila inicial: " + mochila);

        System.out.println("Segundo objeto: " + mochila.get(1));

        mochila.remove("Mapa"); // mochila.remove(1);

        System.out.println("Mochila sin un objeto: " + mochila);

        System.out.println("Numero de objetos restantes: " + mochila.size());
        System.out.println("Objetos restantes: " + mochila);

        System.out.println("=".repeat(30));
        System.out.println("RETO #3");
        System.out.println("=".repeat(30));

        HashMap<String, Integer> tesoros = new HashMap<>();

        tesoros.put("Oro", 100);
        tesoros.put("Plata", 50);
        tesoros.put("Diamantes", 5);

        System.out.println("Tesoros iniciales: " + tesoros);

        int diamantes = tesoros.get("Diamantes");
        System.out.println("Cantidad de diamantes: " + diamantes);

        tesoros.put("Oro", 200);

        System.out.println("Tesoros despues de un cambio: " + tesoros);

        System.out.println("Nueva cantidad de oro: " + tesoros.get("Oro"));

        System.out.println("=".repeat(30));
        System.out.println("RETO FINAL");
        System.out.println("=".repeat(30));

        //Array
        int[] cSecretos = {147, 258, 369};
        System.out.println("Codigos secretos: " + Arrays.toString(cSecretos));

        //ArrayList
        ArrayList<String> exploradores = new ArrayList<>();
        exploradores.add("Juan");
        exploradores.add("Andres");
        exploradores.add("Emanuel");
        System.out.println("Exploradores: " + exploradores);

        //HashMap
        HashMap<String, Integer> tesoroExploradores = new HashMap<>();
        tesoroExploradores.put(exploradores.get(0), 150);
        tesoroExploradores.put(exploradores.get(1), 275);
        tesoroExploradores.put(exploradores.get(2), 200);
        System.out.println("Tesoro Exloradores: " + tesoroExploradores);

        String exploradorConMasOro = "";
        int maxOro = 0;

        for (String explorador : exploradores){
            int oroActual = tesoroExploradores.get(explorador);
            if (oroActual > maxOro){
                maxOro = oroActual;
                exploradorConMasOro = explorador;
            }
        }

        System.out.println("El explorador con mas oro es: " + exploradorConMasOro + " con un total de oro de: " + maxOro);
    }
}