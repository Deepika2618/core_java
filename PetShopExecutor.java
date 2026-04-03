class PetShopExecutor {

    public static void main(String[] args) {

        PetShop ps = new PetShop();

        boolean added= ps.addAccessory("Dog Collar");
        added= ps.addAccessory("Cat Food Bowl");
        added= ps.addAccessory("Pet Bed");
        added= ps.addAccessory("Leash");
       added=  ps.addAccessory("Chew Toy");
        added= ps.addAccessory("Pet Shampoo");
        added= ps.addAccessory("Bird Cage");
        added= ps.addAccessory("Fish Tank");
       added=  ps.addAccessory("Aquarium Filter");
       added=  ps.addAccessory("Pet Brush");
        added= ps.addAccessory("Nail Cutter");
       added=  ps.addAccessory("Pet Carrier");
       added=  ps.addAccessory("Dog Jacket");
       added=  ps.addAccessory("Cat Litter Box");
       added=  ps.addAccessory("Pet Blanket");
       added=  ps.addAccessory("Feeding Bottle");

        ps.getAccessories();
    }
}