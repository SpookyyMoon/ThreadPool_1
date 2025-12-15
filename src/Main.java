import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        List<Double> temperaturasC = List.of(0.0, 10.0, 20.0, 30.0, 40.0, 50.0, 100.0); // Listado de temperaturas
        ExecutorService pool = Executors.newFixedThreadPool(2); // Pool de dos hilos
        List<Future<Double>> temperaturaF = new ArrayList<>(); // Lista de temperatura convertida (Resultado)

        for (double temp : temperaturasC) {
            temperaturaF.add(pool.submit(new Conversor(temp))); // Tarea enviada al executor
        }

        System.out.println("== Convertidor de Celsius a Fahrenheit ==");
        System.out.println("-----------------------------------------");

        for (int i = 0; i < temperaturasC.size(); i++) {
            try {
                double tempC = temperaturasC.get(i);
                double tempF = temperaturaF.get(i).get();
                System.out.println(tempC + " °C -> " + tempF + " °F");
            } catch (InterruptedException | ExecutionException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // Cierre del executor
        pool.shutdown();
    }
}