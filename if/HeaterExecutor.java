class HeaterExecutor {

    public static void main(String[] args) {

        Heater.turnOn();

        Heater.increaseTemperature(30);

        Heater.increaseTemperature(60); 
		

        Heater.decreaseTemperature(20);

        Heater.turnOff();

        Heater.increaseTemperature(10); 
		
    }
}