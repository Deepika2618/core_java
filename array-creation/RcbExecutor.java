class RcbExecutor {

    public static void main(String[] args) {

        Player p1 = new Player();
        p1.playerId = 1;
        p1.playerName = "Virat Kohli";

        Player p2 = new Player();
        p2.playerId = 2;
        p2.playerName = "Faf du Plessis";

        Player p3 = new Player();
        p3.playerId = 3;
        p3.playerName = "Glenn Maxwell";

        Player p4 = new Player();
        p4.playerId = 4;
        p4.playerName = "Rajat Patidar";

        Player p5 = new Player();
        p5.playerId = 5;
        p5.playerName = "Dinesh Karthik";

        Player p6 = new Player();
        p6.playerId = 6;
        p6.playerName = "Anuj Rawat";

        Player p7 = new Player();
        p7.playerId = 7;
        p7.playerName = "Mahipal Lomror";

        Player p8 = new Player();
        p8.playerId = 8;
        p8.playerName = "Shahbaz Ahmed";

        Player p9 = new Player();
        p9.playerId = 9;
        p9.playerName = "Wanindu Hasaranga";

        Player p10 = new Player();
        p10.playerId = 10;
        p10.playerName = "Mohammed Siraj";

        Player p11 = new Player();
        p11.playerId = 11;
        p11.playerName = "Josh Hazlewood";

        Player p12 = new Player();
        p12.playerId = 12;
        p12.playerName = "Harshal Patel";

        Player p13 = new Player();
        p13.playerId = 13;
        p13.playerName = "Karn Sharma";

        Player p14 = new Player();
        p14.playerId = 14;
        p14.playerName = "Suyash Prabhudessai";

        Player p15 = new Player();
        p15.playerId = 15;
        p15.playerName = "Finn Allen";


        // ✅ Array creation
        Player players[] = new Player[15];

        players[0] = p1;
        players[1] = p2;
        players[2] = p3;
        players[3] = p4;
        players[4] = p5;
        players[5] = p6;
        players[6] = p7;
        players[7] = p8;
        players[8] = p9;
        players[9] = p10;
        players[10] = p11;
        players[11] = p12;
        players[12] = p13;
        players[13] = p14;
        players[14] = p15;

		
        for (Player player : players) {
            System.out.println("Player ID: " + player.playerId);
            System.out.println("Player Name: " + player.playerName);
        }
    }
}


