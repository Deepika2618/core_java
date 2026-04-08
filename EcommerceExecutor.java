class EcommerceExecutor{

public static void main(String[] any){

Ecommerce ecom =new Ecommerce();


Product p1 = new Product();
p1.productId = 1;
p1.productName = "Laptop";
p1.productColor = "Gray";
p1.productPrice = 50000;
p1.productBrand = "HP";

boolean added=ecom.createProduct(p1);
System.out.println(added);

Product p2 = new Product();
p2.productId = 2;
p2.productName = "Mobile";
p2.productColor = "Black";
p2.productPrice = 20000;
p2.productBrand = "Samsung";

 added=ecom.createProduct(p2);
System.out.println(added);

Product p3 = new Product();
p3.productId = 3;
p3.productName = "Tablet";
p3.productColor = "White";
p3.productPrice = 30000;
p3.productBrand = "Apple";

 added=ecom.createProduct(p3);
System.out.println(added);

Product p4 = new Product();
p4.productId = 4;
p4.productName = "Headphones";
p4.productColor = "Red";
p4.productPrice = 2000;
p4.productBrand = "Boat";

 added=ecom.createProduct(p4);
System.out.println(added);

Product p5 = new Product();
p5.productId = 5;
p5.productName = "Smart Watch";
p5.productColor = "Black";
p5.productPrice = 5000;
p5.productBrand = "Noise";

 added=ecom.createProduct(p5);
System.out.println(added);

Product p6 = new Product();
p6.productId = 6;
p6.productName = "Keyboard";
p6.productColor = "Black";
p6.productPrice = 1500;
p6.productBrand = "Logitech";

 added=ecom.createProduct(p6);
System.out.println(added);

Product p7 = new Product();
p7.productId = 7;
p7.productName = "Mouse";
p7.productColor = "Gray";
p7.productPrice = 800;
p7.productBrand = "Dell";

 added=ecom.createProduct(p7);
System.out.println(added);

Product p8 = new Product();
p8.productId = 8;
p8.productName = "Monitor";
p8.productColor = "Black";
p8.productPrice = 12000;
p8.productBrand = "LG";

 added=ecom.createProduct(p8);
System.out.println(added);

Product p9 = new Product();
p9.productId = 9;
p9.productName = "Printer";
p9.productColor = "White";
p9.productPrice = 7000;
p9.productBrand = "Canon";

 added=ecom.createProduct(p9);
System.out.println(added);

Product p10 = new Product();
p10.productId = 10;
p10.productName = "Camera";
p10.productColor = "Black";
p10.productPrice = 40000;
p10.productBrand = "Nikon";

 added=ecom.createProduct(p10);
System.out.println(added);

Product p11 = new Product();
p11.productId = 11;
p11.productName = "Speaker";
p11.productColor = "Blue";
p11.productPrice = 3000;
p11.productBrand = "JBL";

 added=ecom.createProduct(p11);
System.out.println(added);

Product p12 = new Product();
p12.productId = 12;
p12.productName = "Power Bank";
p12.productColor = "White";
p12.productPrice = 1500;
p12.productBrand = "Mi";

 added=ecom.createProduct(p12);
System.out.println(added);

Product p13 = new Product();
p13.productId = 13;
p13.productName = "Router";
p13.productColor = "Black";
p13.productPrice = 2500;
p13.productBrand = "TP-Link";

 added=ecom.createProduct(p13);
System.out.println(added);

Product p14 = new Product();
p14.productId = 14;
p14.productName = "Hard Disk";
p14.productColor = "Gray";
p14.productPrice = 6000;
p14.productBrand = "Seagate";

added=ecom.createProduct(p14);
System.out.println(added);

Product p15 = new Product();
p15.productId = 15;
p15.productName = "Pendrive";
p15.productColor = "Silver";
p15.productPrice = 700;
p15.productBrand = "Sandisk";

added=ecom.createProduct(p15);
System.out.println(added);


ecom.getProducts();
}
}