class GardenExecutorTwo{
public static void main(String[] any){


Flower f=new Flower();
Garden g=new Garden(1,"Lal Bhag","Bangalore",f);



f.flowerId=1;
f.flowerName="Rose";

g.createFlower(f);
g.getGradenDetails();
}
}