class WeatherExecutorTwo{

    public static void main(String[] args) {
		
  Climate c = new Climate();
        Weather w = new Weather (1,"Suuny","30 degree",c);

     
        c.climateId = 101;
        c.climateType = "Tropical";
        c.humidityLevel = "60%";

        w.createClimate(c);

        w.getWeatherDetails();
    }
}