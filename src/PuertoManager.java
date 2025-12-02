package Puerto;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PuertoManager {
    private Set <String> IDS;
    private List <Transporte> flota;

    public PuertoManager () {
        this.IDS = new HashSet<>();
        this.flota = new ArrayList<>();
    }
    

    public void agregarTransporte (Transporte t) throws TransporteDuplicadoException, PesoInvalidoException {
        if (t.getPesoCarga() <= 0) {
            throw new PesoInvalidoException ("Error, el peso debe ser mayor a 0");
        }

        if (IDS.contains(t.getId())) {
            throw new TransporteDuplicadoException ("El Transporte ya existe en la flota");
        }

        flota.add(t);
        IDS.add(t.getId());
        System.out.println(t.toString() + " agregado correctamente");
    }

    public void mostrarTodos() {
        for (Transporte f : flota) {
            f.toString();
        }
    }

    public void calcularRecaudacionTotal() {
        double total = 0;
        for (Transporte f : flota) {
            total = total + f.calcularCostoFlete();
        }
        System.out.println("El total es: " + total + ".");
    }

    public void reportarRastreables() {
        for (Transporte f : flota) {
            if (f instanceof Rastreadle){
                System.out.println(f.toString() + "coordenadas: " + ((Rastreadle) f).obtenerCoordenadas());
            }
        }
    }
}
