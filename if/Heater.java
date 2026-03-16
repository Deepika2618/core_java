class Heater {

    static int maxTemperature = 100;  
    static int minTemperature = 20;   
    static int currentTemperature = 0;
    static boolean isOn = false;

    static void turnOn() {
        isOn = true;
        currentTemperature = minTemperature; 
        System.out.println("Heater is ON, Temperature: " + currentTemperature + "°C");
    }

    static void turnOff() {
        isOn = false;
        currentTemperature = 0; 
        System.out.println("Heater is OFF");
    }

    static void increaseTemperature(int increase) {
        if (isOn) { 
            if (increase > 0) {
                if (currentTemperature + increase <= maxTemperature) {
                    currentTemperature += increase;
                    System.out.println("Temperature: " + currentTemperature + "°C");
                } else {
                    System.out.println("Max temperature reached");
                }
            }
        } else {
            System.out.println("Heater is OFF. Turn it ON first.");
        }
    }

    static void decreaseTemperature(int decrease) {
        if (isOn) { 
            if (decrease > 0) {
                if (currentTemperature - decrease >= minTemperature) {
                    currentTemperature -= decrease;
                    System.out.println("Temperature: " + currentTemperature + "°C");
                } else {
                    System.out.println("Min temperature reached");
                }
            }
        } else {
            System.out.println("Heater is OFF. Turn it ON first.");
        }
    }
}