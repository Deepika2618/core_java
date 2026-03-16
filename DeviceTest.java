
public class DeviceTest {
    public static void main(String[] args) {
        
        ElectronicDevice device = new ElectronicDevice();

        device.checkStatus();

        device.turnOn();

        device.turnOn();

        device.turnOff();

        device.checkStatus();
    }
}