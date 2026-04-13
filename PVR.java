class PVR {
    int pvrId;
    String pvrName;
    String pvrLocation;
    Screen screen;
	
	
PVR(int pvrId,String pvrName, String pvrLocation, Screen screen){
	
	this.pvrId=pvrId;
	this.pvrName=pvrName;
	this.pvrLocation=pvrLocation;
	
}
	public boolean  creteScreen(Screen scr){
		this.screen=scr;
	return true;
	}
	
	  public void getPVRDetails() {
        System.out.println("the pvr Id is:" + pvrId);
        System.out.println("the pvr Name is:" + pvrName);
        System.out.println("the pvr Location is:" + pvrLocation);

		
	screen.getScreenDetails();
	}
	}