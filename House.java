class House{
String indoorGames[]=new String[6];
int index;
public boolean addIndoorGame(String indoorGame){
boolean isaddIndoorGameadded=false;
if(index< indoorGames.length){
if(indoorGame!=null && !indoorGame.isEmpty()){
indoorGames[index++]=indoorGame;
isaddIndoorGameadded=true;

}else{
System.out.println("the name is invalid:"+indoorGame);
}
}else{
System.out.println("rhe games are full ");

}
return isaddIndoorGameadded;
}

void getIndoorGameAdded(){
	for(String indoorGame:indoorGames )
		System.out.println("the indoor games are:"+indoorGame);
		}
}