class Ecommerce{
Product products[]=new Product[15];
int index;

public boolean createProduct(Product product){
boolean isProductAdded=false;

boolean isproductIdValid=false;
boolean isProductNameValid=false;
boolean isproductColorValid=false;
boolean isProductPriceValid=false;
boolean isproductBrandValid=false;

if(product.productId>0){
isproductIdValid=true;
}else System.out.println(product.productId+"is invalid");

if(product.productName !=null && !product.productName.isEmpty()){
	isProductNameValid=true;
}else System.out.println(product.productName+"is invalid");

if(product.productColor!=null && !product.productColor.isEmpty()){
isproductColorValid=true;
}else System.out.println(product.productColor+"is invalid");

if(product.productPrice>0){
isProductPriceValid=true;
}else System.out.println(product.productPrice+"is invalid");

if(product.productBrand!=null && !product.productBrand.isEmpty()){
isproductBrandValid=true;
}else System.out.println(product.productBrand+"is invalid");

if(isproductIdValid && isProductNameValid && isproductColorValid && isProductPriceValid && isproductBrandValid){
	products[index++]=product;
	isProductAdded=true;
}
return isProductAdded;
		
}

void getProducts(){
	System.out.println("Product are invoked..........");
	for(Product prod:products){
	
	System.out.println("the product Id is:"+prod.productId);
	System.out.println("the product name is:"+prod.productName);
	System.out.println("the product color is:"+prod.productColor);
	System.out.println("the product Price is:"+prod.productPrice);
	System.out.println("the product Brand is:"+prod.productBrand);
	System.out.println("--------------------");
	System.out.println("--------------------");

}
}
}