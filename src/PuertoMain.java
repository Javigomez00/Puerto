package Puerto;

public class PuertoMain {
    public static void main(String[] args) throws PesoInvalidoException, TransporteDuplicadoException {
        PuertoManager puerto = new PuertoManager();
        Camion C1 = new Camion("2603", 1000, "Europa", 12000);
        Barco B1 = new Barco("333", 20000, "Asia", Contenedores.REFRIGERADO);
        Avion A1 = new Avion("4532", 15000, "Africa", Envios.NORMAL);

        Camion C2 = new Camion("4532", 43432, "NorteAmerica", 7000);
        Avion A2 = new Avion("939393", -54334, "El cielo", Envios.PRIORITARIO);

        puerto.agregarTransporte(C1);
        puerto.agregarTransporte(B1);
        puerto.agregarTransporte(A1);

        try {
            puerto.agregarTransporte(C2);

        } catch (TransporteDuplicadoException e) {
            System.out.println(e.getMessage());
        }

        try {
            puerto.agregarTransporte(A2);

        } catch (PesoInvalidoException e) {
            System.out.println(e.getMessage());
        }

       puerto.calcularRecaudacionTotal();

       puerto.reportarRastreables();
           
    }

}

