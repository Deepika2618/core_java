class Supermarket{

String productNames[]=new String[8];
int index;

//crud operation 
//create method
public boolean addProduct(String product){
    boolean isProductAdded=false;

    if(index < productNames.length){ //if the array length is exceed

        if(product != null && !product.isEmpty()){
            productNames[index++]=product;
            isProductAdded=true;

        }else System.out.println(product + " is invalid");

    }else System.out.println("Supermarket is full of products.......");

    return isProductAdded;
}


public void getProducts(){
    System.out.println("Available products");

    for(String product:productNames)
        System.out.println("Product Names are:"+product);
}
}