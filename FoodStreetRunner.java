class FoodStreetRunner{

public static void main(String[] any){

FoodStreet f=new FoodStreet();
f.streetId=1;
f.streetName="Spice Street";

Stall s=new Stall();
s.stallId=1;
s.stallName="Fast Food Stalls";

f.stall=s;
f.getFoodStreetDetails();
}

}