class Weather {
    int weatherId;
    String weatherType;
    String temperature;
    Climate climate;

    
    Weather(int weatherId, String weatherType, String temperature, Climate climate) {
        this.weatherId = weatherId;
        this.weatherType = weatherType;
        this.temperature = temperature;
        this.climate = climate;
    }

    public void getWeatherDetails() {
        System.out.println("the weather id is:" + weatherId);
        System.out.println("the weather type is:" + weatherType);
        System.out.println("the temperature is:" + temperature);
		
climate.getClimateDetails();
	}
	
	public boolean createClimate(Climate clim){
		this.climate=clim;
		return true;
		
	}
}