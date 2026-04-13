class WeatherExecutor {

    public static void main(String[] args) {

        Weather w = new Weather();
        w.weatherId = 1;
        w.weatherType = "Sunny";
        w.temperature = "30 degree;

        Climate c = new Climate();
        c.climateId = 101;
        c.climateType = "Tropical";
        c.humidityLevel = "60%";

        w.climate = c;

        w.getWeatherDetails();
    }
}