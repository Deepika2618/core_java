class PoliticianExecutorOne{

    public static void main(String[] args) {

 Politician pol = new Politician();
 pol.politicianId = 1;
  pol.politicianName = "Ramesh";
 pol.partyName = "BJP Party";

 Voter voter = new Voter();
 voter.voterId = 101;
 voter.voterName = "Sita";
 voter.voterLocation = "Bangalore";

 pol.createVoter(voter);
 pol.getPoliticianDetails();
    }
}