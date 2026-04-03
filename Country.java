class Country{

String states[]=new String[29];
int index;
public boolean addState(String state){
boolean isStateAdded=false;
if(state!=null && !state.isEmpty()){
	if(index < states.length){
states[index++]=state;
isStateAdded=true;
}else{
System.out.println("array is full");
}
}else{
System.out.println(state+"invalid");
	
}
return isStateAdded;
}
public void getaddState(){
	for (String state:states)
		System.out.println("the country states are"+state);
	
}
}