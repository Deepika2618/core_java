class FoodStreetRunnerOne{

public static void main(String[] any){

FoodStreet f=new FoodStreet();
f.streetId=1;
f.streetName="Foodie Junction";

Stall s=new Stall();
s.stallId=1;
s.stallName="Fries Factory";

f.creatStall(s);
f.getFoodStreetDetails();
}

}