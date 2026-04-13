class PVRExecutorTwo{

public static void main(String[] any){

Screen s=new Screen();

PVR p=new PVR(1,"Garuda Mall","Banglore",s);


s.screenId=1;
s.screenType="Gold Class Screen";

p.creteScreen(s);
p.getPVRDetails();
}
}
