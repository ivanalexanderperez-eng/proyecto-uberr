public static void main(String[] args) {
   // Car car = new Car("AMQ123", new Account("Alexander Perez", "AND123"));
    //car.passenger = 4;
    //car.printDataCar();

    //Car car2 = new Car("QWE567", new Account("Eduardo Sanchez", "AND456"));
    //car2.passenger = 3;
    //car2.printDataCar();

    UberX uberX = new UberX("QWE567", new Account("Eduardo Sanchez", "AND456"), "Chevrolet", "Spark");
    uberX.passenger = 4;
    uberX.printDataCar();

    UberPool uberPool = new UberPool("QWE557", new Account("Maria fernanda", "AND232"), "Honda", "Civic");
    uberPool.passenger = 3;
    uberPool.printDataCar();

    // Marcas aceotadas : Marca -> (Modelo -> anio minimo)
    Map<String, Map<String,Integer>> typeCarAccepted = Map .of (
        "Chevrolet", Map.of("Spark", 2015),
        "Honda", Map.of("Civic", 2018));
    ArrayList<String> seatsMaterial = new ArrayList<String>(List.of("cuero", "Tela"));
}