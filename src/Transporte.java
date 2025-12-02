package Puerto;
import java.util.Objects;

public abstract class Transporte {
    private String id;
    private double pesoCarga;
    public String destino;

    public Transporte () {
    }

    public Transporte(String id, double pesoCarga, String destino) {
        this.id = id;
        this.pesoCarga = pesoCarga;
        this.destino = destino;
    }

    public String getId() {
        return id;
    }

   public double getPesoCarga() {
        return pesoCarga;
    }

    public String getDestino() {
        return destino;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setPesoCarga (double pesoCarga) {
        this.pesoCarga = pesoCarga;
    }

    public void setDestino (String destino) {
        this.destino = destino;
    }

    public abstract double calcularCostoFlete();

    @Override
    public String toString() {
        return "id: " + id + ", peso de carga: " + pesoCarga + ", destino: " + destino + ".";
    }

     @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Transporte that = (Transporte) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}
