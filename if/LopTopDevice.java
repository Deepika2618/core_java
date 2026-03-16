class LaptopExecutor {

    public static void main(String[] args) {

        Laptop.turnOn();

        Laptop.increaseVolume(20);

        Laptop.decreaseVolume(10);

        Laptop.increaseVolume(50);

        Laptop.turnOff();

        Laptop.increaseVolume(5); // trying when laptop is OFF
    }
}