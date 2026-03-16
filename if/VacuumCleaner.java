class VacuumCleaner{
static boolean isConnected;
static int currentSpeed;
static int maxSpeed = 5;
static int minSpeed = 0;

public static boolean onOrOff(){

if(isConnected == false){
   isConnected=true;
   System.out.println("the vacuum cleaner is on");
}else{
isConnected=false;
System.out.println("the vacuum cleaner is off");
}
return isConnected;
 }
public static void increaseSpeed() {
	if (isConnected){
		if(currentSpeed < maxSpeed){
		
	currentSpeed=currentSpeed+1;
	}
		System.out.println("the vacuum cleaner is on "+currentSpeed);
	
}else{
	System.out.println("first turn on the vacuum cleaner");
}
}
 
public static void decreaseSpeed(){
	if(isConnected){
		if (currentSpeed>minSpeed){
			currentSpeed=currentSpeed-1;
		}
		System.out.println("current speed is"+currentSpeed);
	}else{
		System.out.println("first turn on the vacuum cleaner");
	}
}
}

