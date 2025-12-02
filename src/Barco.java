package Puerto;
public class Barco extends Transporte {
    private Contenedores tipoContenedor;

    public Barco() {}

    public Barco (String id, double pesoCarga, String destino, Contenedores tipoContenedor) {
        super(id, pesoCarga, destino);
        this.tipoContenedor = tipoContenedor;
    }

    public Contenedores getTipoContenedor() {
        return tipoContenedor;
    }

    public void setTipoContenedor(Contenedores tipoContenedor) {
        this.tipoContenedor = tipoContenedor;
    }

    @Override
    public double calcularCostoFlete() {
        if(tipoContenedor == Contenedores.REFRIGERADO) {
            return (1500 * this.getPesoCarga()) * 1.2;
        } else {
            return 1500 * this.getPesoCarga();
        }
    }

    @Override
    public String toString() {
        return super.toString() + "Tipo contenedor: " + tipoContenedor; 
    }
}
