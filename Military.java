class Military{

String weaponNames[]=new String[17];
int index;


public boolean addWeapon(String weapon){
    boolean isWeaponAdded=false;

    if(index < weaponNames.length){ 

        if(weapon != null && !weapon.isEmpty()){
            weaponNames[index++]=weapon;
            isWeaponAdded=true;

        }else System.out.println(weapon + " is invalid");

    }else System.out.println("Military is full of weapons.......");

    return isWeaponAdded;
}


public void getWeapons(){
    System.out.println("Available weapon names");

    for(String weapon:weaponNames)
        System.out.println(weapon);
}
}