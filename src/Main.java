public static void main(String[] args) {
    /*Car car = new Car (" AMQ123", new Account("Alexander Perez", "AND123"));
    car.passenger = 4;
    car.printDataCar();

    Car car2 = new Car(" QWE567", new Account("Eduardo Sanchez", "AND876"));
    car2.passenger = 3;
    car2.printDataCar();*/

    UberX uberX = new UberX( "SDF4659", new Account("Pedro Pascal", "SHY4659"), "Chevrolet","Sonic");
    uberX.passenger = 4;
    uberX.printDataCar();

    UberPool uberPool = new UberPool("GEE493", new Account("Ruiz Perez", "9DSF97"), "Dodge", "");
    uberPool.passenger = 3;
    uberPool.printDataCar();

    //Marcas acceptadas: Marca -> (Modelo -> año minimo)
    Map<String, Map<String, Integer>> typeCarAccepted = Map.of(
            "Audi", Map.of("A6", 2018),
            "BMW", Map.of("Series S", 2019));

    ArrayList<String> seatsMaterial = new ArrayList<>(List.of("Piel", "Tela premium"));

}