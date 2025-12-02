package Puerto;
import java.util.Random;

public class Avion extends Transporte implements Rastreadle{
    Envios claseEnvio;

    public Avion () {}

    public Avion (String id, double pesoCarga, String destino, Envios claseEnvio) {
        super(id, pesoCarga, destino);
        this.claseEnvio = claseEnvio;
    }

    public Envios getClaseEnvio() {
        return claseEnvio;
    }

    public void setClaseEnvio(Envios claseEnvio) {
        this.claseEnvio = claseEnvio;
    }

    @Override
    public double calcularCostoFlete() {
        if (claseEnvio == Envios.PRIORITARIO) {
            return 12000 * this.getPesoCarga();
        } else {
            return 8000 * this.getPesoCarga();
        }
    }

        @Override
    public String obtenerCoordenadas() {
        Random random = new Random();
        int coord = 0;
        coord = random.nextInt(100);
        return Integer.toString(coord);
    }
}
