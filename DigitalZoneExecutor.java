class DigitalZoneExecutor {

    public static void main(String[] args) {

        DigitalZone dz = new DigitalZone();

        dz.addLaptopBrand("Dell");
        dz.addLaptopBrand("HP");
        dz.addLaptopBrand("Lenovo");
        dz.addLaptopBrand("Asus");
        dz.addLaptopBrand("Acer");
        dz.addLaptopBrand("Apple");
        dz.addLaptopBrand("MSI");
        dz.addLaptopBrand("Samsung");

        dz.getLaptopBrands();
    }
}