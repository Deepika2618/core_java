class ZeptoExecutor{
public static void main(String[] any){

String iteamName = "Shampoo";
double price = Zepto.search(iteamName);
System.out.println("the price of iteam:"+ iteamName +"is "+price);
iteamName="Burger";price=Zepto.search(iteamName);
System.out.println("the price of iteam:"+ iteamName +"is "+price);
}
}