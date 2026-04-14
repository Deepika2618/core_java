class ZooExecutor {

    public static void main(String[] args) {

Zoo z1 = new Zoo();
z1.zooId = 1;
z1.zooName = "Mysore Zoo";

Zoo z2 = new Zoo();
z2.zooId = 2;
z2.zooName = "Bannerghatta Zoo";

Zoo z3 = new Zoo();
z3.zooId = 3;
z3.zooName = "Nehru Zoological Park";

Zoo z4 = new Zoo();
z4.zooId = 4;
z4.zooName = "Arignar Anna Zoo";

Zoo z5 = new Zoo();
z5.zooId = 5;
z5.zooName = "Indira Gandhi Zoo";

Zoo z6 = new Zoo();
z6.zooId = 6;
z6.zooName = "Alipore Zoo";

Zoo z7 = new Zoo();
z7.zooId = 7;
z7.zooName = "Delhi Zoo";

Zoo z8 = new Zoo();
z8.zooId = 8;
z8.zooName = "Rajiv Gandhi Zoological Park";

Zoo z9 = new Zoo();
z9.zooId = 9;
z9.zooName = "Sanjay Gandhi Zoo";

Zoo z10 = new Zoo();
z10.zooId = 10;
z10.zooName = "Lucknow Zoo";

Zoo z11 = new Zoo();
z11.zooId = 11;
z11.zooName = "Kanpur Zoo";

Zoo z12 = new Zoo();
z12.zooId = 12;
z12.zooName = "Jaipur Zoo";

Zoo z13 = new Zoo();
z13.zooId = 13;
z13.zooName = "Nagpur Zoo";

Zoo z14 = new Zoo();
z14.zooId = 14;
z14.zooName = "Patna Zoo";

Zoo z15 = new Zoo();
z15.zooId = 15;
z15.zooName = "Hyderabad Zoo";


Zoo zoos[] = new Zoo[15];

zoos[0] = z1;
zoos[1] = z2;
zoos[2] = z3;
zoos[3] = z4;
zoos[4] = z5;
zoos[5] = z6;
zoos[6] = z7;
zoos[7] = z8;
zoos[8] = z9;
zoos[9] = z10;
zoos[10] = z11;
zoos[11] = z12;
zoos[12] = z13;
zoos[13] = z14;
zoos[14] = z15;

        
   for (Zoo zoo : zoos) {
            System.out.println("Zoo ID: " + zoo.zooId);
            System.out.println("Zoo Name: " + zoo.zooName);
            
        }
    }
}


