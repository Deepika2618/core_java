class WashingMachinRunner{

    public static void main(String[] args) {

        WashingMachine.turnOn();

        WashingMachine.increaseSpeed(1);

        WashingMachine.increaseSpeed(2);

        WashingMachine.increaseSpeed(1); 

        WashingMachine.decreaseSpeed(2);

        WashingMachine.turnOff();

        WashingMachine.decreaseSpeed(1); 
    }
}