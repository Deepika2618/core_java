class Amazon{

String categoryNames[]=new String[21];
int index;


public boolean addCategory(String category){
    boolean isCategoryAdded=false;

    if(index < categoryNames.length){ 

        if(category != null && !category.isEmpty()){
            categoryNames[index++]=category;
            isCategoryAdded=true;

        }else System.out.println(category + " is invalid");

    }else System.out.println("Amazon is full of categories.......");

    return isCategoryAdded;
}


public void getCategories(){
    System.out.println("Available category names");

    for(String category:categoryNames)
        System.out.println("the categorys are:"+category);
}
}