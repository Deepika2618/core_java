class T20{

String playerNames[]=new String[11];
int index;


public boolean addPlayer(String player){
    boolean isPlayerAdded=false;

    if(index < playerNames.length){ 

        if(player != null && !player.isEmpty()){
            playerNames[index++]=player;
            isPlayerAdded=true;

        }else System.out.println(player + " is invalid");

    }else System.out.println("T20 team is full of players.......");

    return isPlayerAdded;
}

public void getPlayers(){
    System.out.println("Available player names");

    for(String player:playerNames)
        System.out.println("the players names are :"+ player);
}
}