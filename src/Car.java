public class Car {
    Integer id;
    String license;
    String driver;
    Integer passenger;


    public void mostrarEspecificaciones() {
       // System.out.println("" + marca + " " + modelo + " " + memoriaRAM + "GB" + "RAM - Precio: $" + precio + " pesos MXN");
        System.out.println("Matricula= " + id  + " Documento=" + license +  " Conductor=" +  driver + " Pasajero= " + passenger);
    }
}
