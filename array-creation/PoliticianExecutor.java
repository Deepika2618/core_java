class PoliticianExecutor {

    public static void main(String[] args) {

        Politician p1 = new Politician();
        p1.positionId = 1;
        p1.positionName = "President";

        Politician p2 = new Politician();
        p2.positionId = 2;
        p2.positionName = "Vice President";

        Politician p3 = new Politician();
        p3.positionId = 3;
        p3.positionName = "Prime Minister";

        Politician p4 = new Politician();
        p4.positionId = 4;
        p4.positionName = "Chief Minister";

        Politician p5 = new Politician();
        p5.positionId = 5;
        p5.positionName = "Governor";

        Politician p6 = new Politician();
        p6.positionId = 6;
        p6.positionName = "Cabinet Minister";

        Politician p7 = new Politician();
        p7.positionId = 7;
        p7.positionName = "Minister of State";

        Politician p8 = new Politician();
        p8.positionId = 8;
        p8.positionName = "Member of Parliament";

        Politician p9 = new Politician();
        p9.positionId = 9;
        p9.positionName = "Member of Legislative Assembly";

        Politician p10 = new Politician();
        p10.positionId = 10;
        p10.positionName = "Mayor";

        Politician p11 = new Politician();
        p11.positionId = 11;
        p11.positionName = "Deputy Mayor";

        Politician p12 = new Politician();
        p12.positionId = 12;
        p12.positionName = "Councillor";

        Politician p13 = new Politician();
        p13.positionId = 13;
        p13.positionName = "Party President";

        Politician p14 = new Politician();
        p14.positionId = 14;
        p14.positionName = "Ward Member";

        Politician p15 = new Politician();
        p15.positionId = 15;
        p15.positionName = "Panchayat President";

		
		
     Politician politicians[] = new Politician[15];

        politicians[0] = p1;
        politicians[1] = p2;
        politicians[2] = p3;
        politicians[3] = p4;
        politicians[4] = p5;
        politicians[5] = p6;
        politicians[6] = p7;
        politicians[7] = p8;
        politicians[8] = p9;
        politicians[9] = p10;
        politicians[10] = p11;
        politicians[11] = p12;
        politicians[12] = p13;
        politicians[13] = p14;
        politicians[14] = p15;

   
        for (Politician politician : politicians) {
            System.out.println("Position ID: " + politician.positionId);
            System.out.println("Position Name: " + politician.positionName);
            
        }
    }
}


