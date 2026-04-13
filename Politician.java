class Politician {

    int politicianId;
    String politicianName;
    String partyName;
    Voter voter;


    Politician(int politicianId, String politicianName, String partyName, Voter voter) {
        this.politicianId = politicianId;
        this.politicianName = politicianName;
        this.partyName = partyName;
        this.voter = voter;
    }

    public void getPoliticianDetails() {
        System.out.println("the politician id is:" + politicianId);
        System.out.println("the politician name is:" + politicianName);
        System.out.println("the party name is:" + partyName);
	
	voter.getVoterDetails();

	}
	
	public boolean createVoter(Voter vote){
		this.voter=vote;
		return true;
		
	}
	}