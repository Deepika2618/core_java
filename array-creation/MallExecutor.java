class MallExecutor {

    public static void main(String[] args) {

        Mall m1 = new Mall();
        m1.mallId = 1;
        m1.mallName = "Orion Mall";

        Mall m2 = new Mall();
        m2.mallId = 2;
        m2.mallName = "Forum Mall";

        Mall m3 = new Mall();
        m3.mallId = 3;
        m3.mallName = "Garuda Mall";

        Mall m4 = new Mall();
        m4.mallId = 4;
        m4.mallName = "UB City Mall";

        Mall m5 = new Mall();
        m5.mallId = 5;
        m5.mallName = "Gopalan Mall";

        Mall m6 = new Mall();
        m6.mallId = 6;
        m6.mallName = "GT World Mall";

        Mall m7 = new Mall();
        m7.mallId = 7;
        m7.mallName = "Esteem Mall";

        Mall m8 = new Mall();
        m8.mallId = 8;
        m8.mallName = "Elements Mall";

        Mall m9 = new Mall();
        m9.mallId = 9;
        m9.mallName = "Total Mall";

        Mall m10 = new Mall();
        m10.mallId = 10;
        m10.mallName = "Lulu Mall";

        Mall m11 = new Mall();
        m11.mallId = 11;
        m11.mallName = "Phoenix Marketcity";

        Mall m12 = new Mall();
        m12.mallId = 12;
        m12.mallName = "Inorbit Mall";

        Mall m13 = new Mall();
        m13.mallId = 13;
        m13.mallName = "Central Mall";

        Mall m14 = new Mall();
        m14.mallId = 14;
        m14.mallName = "Mantri Square";

        Mall m15 = new Mall();
        m15.mallId = 15;
        m15.mallName = "Brigade Gateway Mall";


        Mall malls[] = new Mall[15];

        malls[0] = m1;
        malls[1] = m2;
        malls[2] = m3;
        malls[3] = m4;
        malls[4] = m5;
        malls[5] = m6;
        malls[6] = m7;
        malls[7] = m8;
        malls[8] = m9;
        malls[9] = m10;
        malls[10] = m11;
        malls[11] = m12;
        malls[12] = m13;
        malls[13] = m14;
        malls[14] = m15;


        for (Mall mall : malls) {
            System.out.println("Mall ID: " + mall.mallId);
            System.out.println("Mall Name: " + mall.mallName);
        }
    }
}


class Mall {
    int mallId;
    String mallName;
    String location;
}