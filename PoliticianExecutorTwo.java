class PoliticianExecutorTwo{

    public static void main(String[] args) {


 Voter voter = new Voter();
 
 Politician pol = new Politician(1,"Ram","BJP", voter);

 voter.voterId = 101;
 voter.voterName = "Sita";
 voter.voterLocation = "Bangalore";

 pol.createVoter(voter);
 pol.getPoliticianDetails();
    }
}