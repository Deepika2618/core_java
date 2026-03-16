class Bulb {

    static int maxBrightness = 5;   // e.g., 1=Dim, 5=Bright
    static int minBrightness = 0;   // 0 = OFF
    static int currentBrightness = 0;
    static boolean isOn = false;

    static void turnOn() {
        isOn = true;
        currentBrightness = 1; // default brightness when turned on
        System.out.println("Bulb is ON, Brightness: " + currentBrightness);
    }

    static void turnOff() {
        isOn = false;
        currentBrightness = 0;
        System.out.println("Bulb is OFF");
    }

    static void increaseBrightness(int increase) {
        if (isOn) { // Check if bulb is ON
            if (increase > 0) {
                if (currentBrightness + increase <= maxBrightness) {
                    currentBrightness += increase;
                    System.out.println("Brightness: " + currentBrightness);
                } else {
                    System.out.println("Max brightness reached");
                }
            }
        } else {
            System.out.println("Bulb is OFF. Turn it ON first.");
        }
    }

    static void decreaseBrightness(int decrease) {
        if (isOn) { // Check if bulb is ON
            if (decrease > 0) {
                if (currentBrightness - decrease >= minBrightness) {
                    currentBrightness -= decrease;
                    System.out.println("Brightness: " + currentBrightness);
                } else {
                    System.out.println("Min brightness reached");
                }
            }
        } else {
            System.out.println("Bulb is OFF. Turn it ON first.");
        }
    }
}