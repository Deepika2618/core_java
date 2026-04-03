class MaggiExecutor {

    public static void main(String[] args) {

        Maggi mg = new Maggi();

        boolean added= mg.addIngredient("Noodles");
       added=  mg.addIngredient("Masala");
        added= mg.addIngredient("Salt");
        added= mg.addIngredient("Oil");
       added=  mg.addIngredient("Vegetables");
       added=  mg.addIngredient("Water");
        added= mg.addIngredient("Carrot");
       added=  mg.addIngredient("Beans");
       added=  mg.addIngredient("Peas");
        added= mg.addIngredient("Onion");
        added= mg.addIngredient("Garlic");
        added= mg.addIngredient("Chilli");

        mg.getIngredients();
    }
}