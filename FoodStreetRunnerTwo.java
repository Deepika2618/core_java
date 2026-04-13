class FoodStreetRunnerTwo{

public static void main(String[] any){

Stall s=new Stall();

FoodStreet f=new FoodStreet(1,"Tasty Lane",s);

s.stallId=1;
s.stallName="Pizza Palace";

f.creatStall(s);
f.getFoodStreetDetails();
}

}