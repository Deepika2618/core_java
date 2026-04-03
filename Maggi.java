class Maggi{

String ingredients[]=new String[12];
int index;


public boolean addIngredient(String ingredient){
    boolean isIngredientAdded=false;

    if(index < ingredients.length){ 

        if(ingredient != null && !ingredient.isEmpty()){
            ingredients[index++]=ingredient;
            isIngredientAdded=true;

        }else System.out.println(ingredient + " is invalid");

    }else System.out.println("Maggi is full of ingredients.......");

    return isIngredientAdded;
}


public void getIngredients(){
    System.out.println("Available ingredients");

    for(String ingredient:ingredients)
        System.out.println("the ingredients are:"+ingredient);
}
}