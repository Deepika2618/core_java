class FanExecutorOne{

public static void main(String[] an){

Fan fan=new Fan();
fan.fanId=1;
fan.fanName="Bajaj";

Capacitor cap=new Capacitor();
cap.capacitorId=1;
cap.capacitorName="Bajaj";

fan.createCapacitor(cap);
fan.getFanDetails();
}
}