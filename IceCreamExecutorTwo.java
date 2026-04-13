class IceCreamExecutorTwo{

    public static void main(String[] args) {

	    Flavor fla = new Flavor();
        IceCream ice = new IceCream(1,"Amul",50.0,fla);
       
        fla.flavorId = 101;
        fla.flavorName = "Chocolate";
        fla.tasteType = "Sweet";

        ice.createflavor(fla);
        ice.getIceCreamDetails();
    }
}