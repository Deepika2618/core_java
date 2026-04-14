class GardenExecutor{

public static void main(String[] any){

Garden g1=new Garden();
g1.gardenId=1;
g1.gardenName="Rose Garden";

Garden g2=new Garden();
g2.gardenId=2;
g2.gardenName="Lily Garden";

Garden g3=new Garden();
g3.gardenId=3;
g3.gardenName="Tulip Garden";

Garden g4=new Garden();
g4.gardenId=4;
g4.gardenName="Sunflower Garden";

Garden g5=new Garden();
g5.gardenId=5;
g5.gardenName="Jasmine Garden";

Garden g6=new Garden();
g6.gardenId=6;
g6.gardenName="Lotus Garden";

Garden g7=new Garden();
g7.gardenId=7;
g7.gardenName="Orchid Garden";

Garden g8=new Garden();
g8.gardenId=8;
g8.gardenName="Butterfly ";

Garden g9=new Garden();
g9.gardenId=9;
g9.gardenName="Herbal Garden";

Garden g10=new Garden();
g10.gardenId=10;
g10.gardenName="Botanical Garden";

Garden g11=new Garden();
g11.gardenId=11;
g11.gardenName="Zen Garden";

Garden g12=new Garden();
g12.gardenId=12;
g12.gardenName="Tropical Garden";

Garden g13=new Garden();
g13.gardenId=13;
g13.gardenName="Vegetable Garden";

Garden g14=new Garden();
g14.gardenId=14;
g14.gardenName="Flower Garden";

Garden g15=new Garden();
g15.gardenId=15;
g15.gardenName="Green Paradise Garden";


Garden gardens[]=new Garden[15];

gardens[0]=g1;
gardens[1]=g2;
gardens[2]=g3;
gardens[3]=g4;
gardens[4]=g5;
gardens[5]=g6;
gardens[6]=g7;
gardens[7]=g8;
gardens[8]=g9;
gardens[9]=g10;
gardens[10]=g11;
gardens[11]=g12;
gardens[12]=g13;
gardens[13]=g14;
gardens[14]=g15;

for(Garden garden:gardens){
System.out.println("the garden id is:"+garden.gardenId);
System.out.println("the garden Name is:"+garden.gardenName);


}
}

}