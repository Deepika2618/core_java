class OvenExecutor {

    public static void main(String[] args) {

        Oven.turnOn();

        Oven.increaseTemperature(50);

        Oven.increaseTemperature(200); // should show max temperature reached

        Oven.decreaseTemperature(30);

        Oven.turnOff();

        Oven.increaseTemperature(10); // trying when OFF
    }
}