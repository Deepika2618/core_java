class PetShop{

String accessories[]=new String[16];
int index;


public boolean addAccessory(String accessory){
    boolean isAccessoryAdded=false;

    if(index < accessories.length){ 

        if(accessory != null && !accessory.isEmpty()){
            accessories[index++]=accessory;
            isAccessoryAdded=true;

        }else System.out.println(accessory + " is invalid");

    }else System.out.println("Pet shop is full of accessories.......");

    return isAccessoryAdded;
}


public void getAccessories(){
    System.out.println("Available accessories");

    for(String accessory:accessories)
        System.out.println("the accessory names are:"+accessory);
}
}