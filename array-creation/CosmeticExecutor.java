class CosmeticExecutor{

public static void main(String[] any){

Cosmetic c1=new Cosmetic();
c1.productId=1;
c1.productName="Lipstick";
c1. price=100;

Cosmetic c2=new Cosmetic();
c2.productId=2;
c2.productName="Aurora Grace";
c2. price=200;

Cosmetic c3=new Cosmetic();
c3.productId=3;
c3.productName="The Ivory Edit";
c3. price=250;

Cosmetic c4=new Cosmetic();
c4.productId=4;
c4.productName="Silken Touch";
c4. price=100;

Cosmetic c5=new Cosmetic();
c5.productId=5;
c5.productName="Golden Hour Glam";
c1. price=100;

Cosmetic c6=new Cosmetic();
c6.productId=6;
c6.productName="Blush & Bloom";
c6. price=300;

Cosmetic c7=new Cosmetic();
c7.productId=7;
c7.productName="Rose Veil";
c7. price=150;

Cosmetic c8=new Cosmetic();
c8.productId=8;
c8.productName="Belle Aesthetique";
c8. price=180;

Cosmetic c9=new Cosmetic();
c9.productId=9;
c9.productName="Mirror & Muse";
c9. price=190;

Cosmetic c10=new Cosmetic();
c10.productId=10;
c10.productName="Halo & Hue";
c10. price=200;

Cosmetic c11=new Cosmetic();
c11.productId=11;
c11.productName="Pure Grace Beauty";
c11. price=220;

Cosmetic c12=new Cosmetic();
c12.productId=12;
c12.productName="Chic Petal Co.";
c12. price=250;

Cosmetic c13=new Cosmetic();
c13.productId=13;
c13.productName="Ivory Belle";
c13. price=290;

Cosmetic c14=new Cosmetic();
c14.productId=14;
c14.productName="Glow & Grace";
c14. price=230

Cosmetic c15=new Cosmetic();
c15.productId=15;
c15.productName="Velvet Bloom";
c15. price=260;

Cosmetic cosmetics[]=new Cosmetic[15];
cosmetics[0]=c1;
cosmetics[1]=c2;
cosmetics[2]=c3;
cosmetics[3]=c4;
cosmetics[4]=c5;
cosmetics[5]=c6;
cosmetics[6]=c7;
cosmetics[7]=c8;
cosmetics[8]=c9;
cosmetics[9]=c10;
cosmetics[10]=c11;
cosmetics[11]=c12;
cosmetics[12]=c13;
cosmetics[13]=c14;
cosmetics[14]=c15;

for(Cosmetic cosm:cosmetics){
System.out.println("The Product Id is:"+cosm.productId) ;
System.out.println("The product Name is:"+cosm.productName);
System.out.println("The product Price is:"+cosm.price);

}
}

}