class CartoonExecutor {

    public static void main(String[] args) {

Cartoon c1 = new Cartoon();
c1.cartoonId = 1;
c1.cartoonName = "Tom and Jerry";

Cartoon c2 = new Cartoon();
c2.cartoonId = 2;
c2.cartoonName = "Doraemon";

Cartoon c3 = new Cartoon();
c3.cartoonId = 3;
        c3.cartoonName = "Shinchan";

Cartoon c4 = new Cartoon();
c4.cartoonId = 4;
c4.cartoonName = "Pokemon";

Cartoon c5 = new Cartoon();
c5.cartoonId = 5;
c5.cartoonName = "Ben 10";

Cartoon c6 = new Cartoon();
c6.cartoonId = 6;
c6.cartoonName = "Chhota Bheem";

Cartoon c7 = new Cartoon();
c7.cartoonId = 7;
c7.cartoonName = "Oggy and the Cockroaches";

Cartoon c8 = new Cartoon();
c8.cartoonId = 8;
c8.cartoonName = "Mr. Bean Animated";

Cartoon c9 = new Cartoon();
c9.cartoonId = 9;
c9.cartoonName = "Powerpuff Girls";

Cartoon c10 = new Cartoon();
c10.cartoonId = 10;
c10.cartoonName = "Dragon Ball Z";

Cartoon c11 = new Cartoon();
c11.cartoonId = 11;
c11.cartoonName = "Scooby Doo";

Cartoon c12 = new Cartoon();
c12.cartoonId = 12;
c12.cartoonName = "Peppa Pig";

Cartoon c13 = new Cartoon();
c13.cartoonId = 13;
c13.cartoonName = "Ninja Hattori";

Cartoon c14 = new Cartoon();
c14.cartoonId = 14;
c14.cartoonName = "Motu Patlu";

Cartoon c15 = new Cartoon();
c15.cartoonId = 15;
c15.cartoonName = "Adventure Time";

		
Cartoon cartoons[] = new Cartoon[15];

    cartoons[0] = c1;
    cartoons[1] = c2;
    cartoons[2] = c3;
    cartoons[3] = c4;
    cartoons[4] = c5;
    cartoons[5] = c6;
    cartoons[6] = c7;
    cartoons[7] = c8;
    cartoons[8] = c9;
    cartoons[9] = c10;
    cartoons[10] = c11;
    cartoons[11] = c12;
    cartoons[12] = c13;
    cartoons[13] = c14;
    cartoons[14] = c15;


   for (Cartoon cartoon : cartoons) {
            System.out.println("Cartoon ID: " + cartoon.cartoonId);
            System.out.println("Cartoon Name: " + cartoon.cartoonName);
        }
    }
}



