class PVRExecutorOne{

public static void main(String[] any){

PVR p=new PVR();
p.pvrId=1;
p.pvrName="Forum Mall";
p.pvrLocation="Bangalore";

Screen s=new Screen();
s.screenId=1;
s.screenType="4DX Screen";

p.creteScreen(s);
p.getPVRDetails();
}
}
