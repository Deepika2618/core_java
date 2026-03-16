class MixerGrainderRunner{


    public static void main(String[] args) {

        MixerGrinder.turnOn();

        MixerGrinder.increaseSpeed(2);

        MixerGrinder.increaseSpeed(3);

        MixerGrinder.increaseSpeed(1); // should show max speed reached

        MixerGrinder.decreaseSpeed(2);

        MixerGrinder.turnOff();

        MixerGrinder.decreaseSpeed(1); // trying when OFF
    }
}