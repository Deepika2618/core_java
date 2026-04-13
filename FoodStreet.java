class FoodStreet {

    int streetId;
    String streetName;
    String location;
    Stall stall;
	
FoodStreet(int streetId,String streetName,Stall stall){
		this.streetId=streetId;
		this.streetName=streetName;
		
	}
	 public void getFoodStreetDetails(){
	 
     System.out.println("the street Id is:" + streetId);
     System.out.println("the street Name is:" + streetName);

	 
	 stall.getStallDetails();
	 }
	 
	 public boolean creatStall(Stall sta){
		 this.stall=sta;
		 return true;
	 }
	 }
