class FanExecutor{

public static void main(String[] any){

Fan fan=new Fan();
fan.fanId=1;
fan.fanName="Bajaj";

Capacitor cap=new Capacitor();
cap.capacitorId=1;
cap.capacitorName="";

fan.capacitor=cap;
fan.getFanDetails();
}
}