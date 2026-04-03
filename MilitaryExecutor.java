class MilitaryExecutor {

    public static void main(String[] args) {

        Military mil = new Military();

        boolean added= mil.addWeapon("Rifle");
        added= mil.addWeapon("Pistol");
        added= mil.addWeapon("Machine Gun");
        added= mil.addWeapon("Sniper Rifle");
       added=  mil.addWeapon("Grenade");
       added=  mil.addWeapon("Rocket Launcher");
        added= mil.addWeapon("Missile");
        added= mil.addWeapon("Tank");
        added= mil.addWeapon("Fighter Jet");
        added= mil.addWeapon("Warship");
        added= mil.addWeapon("Submarine");
       added=  mil.addWeapon("Drone");
       added=  mil.addWeapon("Mortar");
       added=  mil.addWeapon("Cannon");
       added=  mil.addWeapon("Torpedo");
       added=  mil.addWeapon("Radar System");
       added=  mil.addWeapon("Armored Vehicle");

        mil.getWeapons();
    }
}