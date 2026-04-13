class Crop {
    int cropId;
    String cropName;
    String cropType;
    Season season;

 

    Crop(int cropId, String cropName, String cropType, Season season) {
        this.cropId = cropId;
        this.cropName = cropName;
        this.cropType = cropType;
        this.season = season;
    }

    public void getCropDetails() {
        System.out.println("the crop id is:" + cropId);
        System.out.println("the crop name is:" + cropName);
        System.out.println("the crop type is:" + cropType);
		
	season.getSeasonDetails();
	}
	public boolean createSeason(Season sea){
		
		this.season=sea;
		return true;
		
	}
	}