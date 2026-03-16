class Tv {
static boolean isConnected;
static int currentVolume;
static int maxVolume=7;
static int minVolume;

public static boolean onOrOff(){
	System.out.println("onOrOff started");
	if(isConnected==false){
		isConnected=true;
	}else{
		isConnected=false;	
	}
	System.out.println("onOrOff ended");
	return isConnected;
	}
	
	public static void increaseVolume(){
		//booleane value=isConnected;
		//if(value)
			
		if(isConnected){
			if(currentVolume<maxVolume){
			currentVolume=currentVolume+1;}
			System.out.println("the currentVolume is"+currentVolume);
		}else{
		
			System.out.println("gube.. khan kansthilva..first tv na on maduu...");
			
		}
	}
		public static void decreaseVolume(){
			
			if(isConnected){
				if(currentVolume>minVolume)
					currentVolume=currentVolume-1;
				System.out.println("the currentVolume is"+currentVolume);
				
			}else{
		
				System.out.println("the tv is on");
			
			}
		}
	
}

    
	/*static int maxVolume = 10;
    static int minVolume = 0;
    static int currentVolume = 5;
    static boolean isOn = false;

    static void turnOn() {
        isOn = true;
        System.out.println("TV is ON");
    }

    static void turnOff() {
        isOn = false;
        System.out.println("TV is OFF");
    }

    static void increaseVolume(int increase) {

        if (isOn) {                         
            if (increase > 0) {             
                if (currentVolume + increase <= maxVolume) {   
                    currentVolume = currentVolume + increase;
                    System.out.println("Volume: " + currentVolume);
                } else {
                    System.out.println("Max volume reached");
                }
            }
        } else {
            System.out.println("TV is OFF. Turn it ON first.");
        }
    }
}*/