class Garden {
    int gardenId;
    String gardenName;
    String gardenLocation;
    Flower flower;
	
	Garden(int gardenId,String gardenName,String gardenLocation ,Flower flower){
		this.gardenId=gardenId;
		this.gardenName=gardenName;
		this.gardenLocation=gardenLocation;
		
	}
	
	void getGradenDetails(){
	 System.out.println("the garden Id is:" + gardenId);
        System.out.println("the garden name is:" + gardenName);
        System.out.println("the garden Location  is:" + gardenLocation);
		
		
		flower.getFlowerDetails();
		
    }
	public boolean createFlower(Flower flow){
		this.flower=flow;
		return true;
	}
	}