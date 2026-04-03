class StateElectionExecutor {

public static void main(String[] args) {

   StateElection se = new StateElection();

    boolean added=se.addParty("BJP");
      added=se.addParty("Congress");
     added=se.addParty("JD(S)");
      added=se.addParty("AAP");
      added=se.addParty("TMC");
    added=se.addParty("DMK");
      added=se.addParty("Shiv Sena");

        se.getParties();
    }
}