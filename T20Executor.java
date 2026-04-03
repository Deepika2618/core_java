class T20Executor {

    public static void main(String[] args) {

        T20 team = new T20();

       boolean added= team.addPlayer("Virat Kohli");
        added= team.addPlayer("Rohit Sharma");
        added= team.addPlayer("KL Rahul");
        added= team.addPlayer("Hardik Pandya");
        added= team.addPlayer("MS Dhoni");
        added= team.addPlayer("Ravindra Jadeja");
        added= team.addPlayer("Jasprit Bumrah");
        added= team.addPlayer("Shubman Gill");
        added= team.addPlayer("Suryakumar Yadav");
        added= team.addPlayer("Rishabh Pant");
        added= team.addPlayer("Mohammed Shami");

        team.getPlayers();
    }
}