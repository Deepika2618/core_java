class Mobile{

    static int maxVolume = 100;
    static int minVolume = 0;
    static int currentVolume = 50;
    static boolean isOn = false;

    static void turnOn() {
        isOn = true;
        System.out.println("Mobile is ON");
    }

    static void turnOff() {
        isOn = false;
        System.out.println("Mobile is OFF");
    }

    static void increaseVolume(int increase) {
        if (isOn) { // Check Mobile is ON
            if (increase > 0) {
                if (currentVolume + increase <= maxVolume) {
                    currentVolume += increase;
                    System.out.println("Volume: " + currentVolume);
                } else {
                    System.out.println("Max volume reached");
                }
            }
        } else {
            System.out.println("Mobile is OFF. Turn it ON first.");
        }
    }

    static void decreaseVolume(int decrease) {
        if (isOn) { // Check Mobile is ON
            if (decrease > 0) {
                if (currentVolume - decrease >= minVolume) {
                    currentVolume -= decrease;
                    System.out.println("Volume: " + currentVolume);
                } else {
                    System.out.println("Min volume reached");
                }
            }
        } else {
            System.out.println("Mobile is OFF. Turn it ON first.");
        }
    }
}