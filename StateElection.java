class StateElection{

String partyNames[]=new String[7];
int index;


public boolean addParty(String party){
    boolean isPartyAdded=false;

    if(index < partyNames.length){ 

        if(party != null && !party.isEmpty()){
            partyNames[index++]=party;
            isPartyAdded=true;

        }else System.out.println(party + " is invalid");

    }else System.out.println("State election is full of parties.......");

    return isPartyAdded;
}

//read method
public void getParties(){
    System.out.println("Available party names");

    for(String party:partyNames)
        System.out.println("the StateElection pary names are:"+party);
}
}