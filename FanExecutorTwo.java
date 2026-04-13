class FanExecutorTwo{

public static void main(String[] an){

Capacitor cap=new Capacitor();
Fan fan=new Fan(1,"Bajaj","Bajaj",cap);

cap.capacitorId=1;
cap.capacitorName="Bajaj";

fan.createCapacitor(cap);
fan.getFanDetails();
}
}