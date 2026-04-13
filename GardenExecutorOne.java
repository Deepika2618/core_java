class GardenExecutorOne{
public static void main(String[] any){

Garden g=new Garden();
g.gardenId=1;
g.gardenName="Lal Bhag";
g.gardenLocation="Banglore";

Flower f=new Flower();
f.flowerId=1;
f.flowerName="Rose";

g.createFlower(f);
g.getGradenDetails();
}
}