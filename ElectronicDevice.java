class ElectronicDevice {
   
    private boolean isOn;

   
    public ElectronicDevice() {
        isOn = false;
    }

    
    public void turnOn() {
        if (!isOn) {
            isOn = true;
            System.out.println("The device is now ON.");
        } else {
            System.out.println("The device is already ON.");
        }
    }

  
    public void turnOff() {
        if (isOn) {
            isOn = false;
            System.out.println("The device is now OFF.");
        } else {
            System.out.println("The device is already OFF.");
        }
    }

    public void checkStatus() {
        if (isOn) {
            System.out.println("Device status: ON");
        } else {
            System.out.println("Device status: OFF");
        }
    }
}
