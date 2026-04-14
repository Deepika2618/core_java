class IplExecutor {

    public static void main(String[] args) {

        Ipl t1 = new Ipl();
        t1.teamId = 1;
        t1.teamName = "Royal Challengers Bangalore";

        Ipl t2 = new Ipl();
        t2.teamId = 2;
        t2.teamName = "Mumbai Indians";

        Ipl t3 = new Ipl();
        t3.teamId = 3;
        t3.teamName = "Chennai Super Kings";

        Ipl t4 = new Ipl();
        t4.teamId = 4;
        t4.teamName = "Kolkata Knight Riders";

        Ipl t5 = new Ipl();
        t5.teamId = 5;
        t5.teamName = "Delhi Capitals";

        Ipl t6 = new Ipl();
        t6.teamId = 6;
        t6.teamName = "Sunrisers Hyderabad";

        Ipl t7 = new Ipl();
        t7.teamId = 7;
        t7.teamName = "Rajasthan Royals";

        Ipl t8 = new Ipl();
        t8.teamId = 8;
        t8.teamName = "Punjab Kings";

        Ipl t9 = new Ipl();
        t9.teamId = 9;
        t9.teamName = "Lucknow Super Giants";

        Ipl t10 = new Ipl();
        t10.teamId = 10;
        t10.teamName = "Gujarat Titans";

        Ipl t11 = new Ipl();
        t11.teamId = 11;
        t11.teamName = "Deccan Chargers";

        Ipl t12 = new Ipl();
        t12.teamId = 12;
        t12.teamName = "Pune Warriors India";

        Ipl t13 = new Ipl();
        t13.teamId = 13;
        t13.teamName = "Rising Pune Supergiant";

        Ipl t14 = new Ipl();
        t14.teamId = 14;
        t14.teamName = "Kochi Tuskers Kerala";

        Ipl t15 = new Ipl();
        t15.teamId = 15;
        t15.teamName = "Gujarat Lions";


        Ipl teams[] = new Ipl[15];

        teams[0] = t1;
        teams[1] = t2;
        teams[2] = t3;
        teams[3] = t4;
        teams[4] = t5;
        teams[5] = t6;
        teams[6] = t7;
        teams[7] = t8;
        teams[8] = t9;
        teams[9] = t10;
        teams[10] = t11;
        teams[11] = t12;
        teams[12] = t13;
        teams[13] = t14;
        teams[14] = t15;

      
        for (Ipl team : teams) {
            System.out.println("Team ID: " + team.teamId);
            System.out.println("Team Name: " + team.teamName);
        }
    }
}


