class IceCreamExecutorOne {

    public static void main(String[] args) {

        IceCream ice = new IceCream();
        ice.iceCreamId = 1;
        ice.brand = "Amul";
        ice.price = 50.0;

        Flavor fla = new Flavor();
        fla.flavorId = 101;
        fla.flavorName = "Chocolate";
        fla.tasteType = "Sweet";

        ice.createflavor(fla);
        ice.getIceCreamDetails();
    }
}