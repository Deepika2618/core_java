class WorldCup {

    
    static String tournamentName = "ICC Cricket World Cup";
    static int totalGroups = 4;
    static int totalTeams = 20;

    static String teamNameA[] ={"India","Australia","England","Pakistan","New Zealand"};
   static String teamNameB[] ={"South Africa","Sri Lanka","Bangladesh","Afganistan","West Indies"};
  static String teamNameC[] ={"NetherLands","Ireland","Zimbabwe","Scotland","Nepal"};
   static  String teamNameD[] ={"UAE","USA","Canada","Oman","Namibia"};

    public static void main(String[] args) {

        System.out.println("Tournament Name: " + tournamentName);
        System.out.println("Total Groups: " + totalGroups);
        System.out.println("Total Teams: " + totalTeams);
        System.out.println();

        displayGroupA();
        displayGroupB();
        displayGroupC();
        displayGroupD();
    }

   

    static void displayGroupA() {
        System.out.println("Group A Teams:");
        for(String team : teamNameA) {
            System.out.println(team);
        }
        System.out.println();
    }

    static void displayGroupB() {
        System.out.println("Group B Teams:");
        for(String team : teamNameB) {
            System.out.println(team);
        }
        System.out.println();
    }

    static void displayGroupC() {
        System.out.println("Group C Teams:");
        for(String team : teamNameC) {
            System.out.println(team);
        }
        System.out.println();
    }

    static void displayGroupD() {
        System.out.println("Group D Teams:");
        for(String team : teamNameD) {
            System.out.println(team);
        }
        System.out.println();
    }
}