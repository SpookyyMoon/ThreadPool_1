import java.util.concurrent.Callable;

public class Conversor implements Callable<Double> {
    private final double celsius;

    public Conversor(double celsius) {
        this.celsius = celsius;
    }

    @Override
    public Double call() {
        return celsius * 9 / 5 + 32;
    }
}