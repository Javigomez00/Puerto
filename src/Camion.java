package Puerto;

import java.util.Random;

public class Camion extends Transporte implements Rastreadle {
    private double distanciaKM;

    public Camion() {}

    public Camion (String id, double pesoCarga, String destino, double distanciaKM) {
        super(id, pesoCarga, destino);
        this.distanciaKM = distanciaKM;
    }

    public double getDistanciaKM() {
        return distanciaKM;
    }

    public void setDistanciaKM(double DistanciaKM) {
        this.distanciaKM = DistanciaKM;
    }

    public double calcularCostoFlete() {
        return (2500 * this.getPesoCarga()) + (50 * distanciaKM);
    }

    @Override
    public String toString() {
        return super.toString() + "Distancia en KM: " + distanciaKM;
    }

    @Override
    public String obtenerCoordenadas() {
        Random random = new Random();
        int coord = 0;
        coord = random.nextInt(100);
        return Integer.toString(coord);
    }
}
