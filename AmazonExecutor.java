class AmazonExecutor {

    public static void main(String[] args) {

        Amazon am = new Amazon();

        boolean added=am.addCategory("Electronics");
       added= am.addCategory("Mobiles");
        added=am.addCategory("Laptops");
       added= am.addCategory("Fashion");
        added=am.addCategory("Men Clothing");
        added=am.addCategory("Women Clothing");
        added=am.addCategory("Home & Kitchen");
        added=am.addCategory("Furniture");
        added=am.addCategory("Books");
        added=am.addCategory("Toys");
        added=am.addCategory("Beauty");
       added= am.addCategory("Grocery");
       added= am.addCategory("Sports");
       added= am.addCategory("Automotive");
        added=am.addCategory("Jewellery");
        added=am.addCategory("Shoes");
       added= am.addCategory("Watches");
        added=am.addCategory("Pet Supplies");
       added= am.addCategory("Baby Products");
        added=am.addCategory("Health");
      added=  am.addCategory("Music");

        am.getCategories();
    }
}