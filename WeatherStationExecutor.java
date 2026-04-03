class WeatherStationExecutor {

    public static void main(String[] args) {

        WeatherStation ws = new WeatherStation();

        boolean added= ws.addTemperature("28°C");
        added= ws.addTemperature("30°C");
        added= ws.addTemperature("27°C");
        added= ws.addTemperature("29°C");
       added= ws.addTemperature("31°C");
       added= ws.addTemperature("32°C");
       added= ws.addTemperature("26°C");
       added= ws.addTemperature("25°C");
        added=ws.addTemperature("33°C");
       added= ws.addTemperature("34°C");
       added= ws.addTemperature("35°C");
       added= ws.addTemperature("24°C");
       added= ws.addTemperature("23°C");
       added= ws.addTemperature("22°C");
       added= ws.addTemperature("21°C");
       added= ws.addTemperature("20°C");
       added= ws.addTemperature("19°C");

        ws.getTemperatures();
    }
}