class Fan {
int fanId;
String fanName;
String fanBrand;
Capacitor capacitor;


Fan(int fanId,String fanName,String fanBrand, Capacitor capacitor){
	this.fanId=fanId;
	this.fanName=fanName;
	this.fanBrand=fanBrand;
	
	}
public void getFanDetails(){
System.out.println("the fan Id is:"+fanId);
System.out.println("the fan Name is:"+fanName);
System.out.println("the fan Brand is:"+fanBrand);

capacitor.getCapacitorDetails();
}

public boolean createCapacitor(Capacitor capacitor){
	this.capacitor=capacitor;
	return true;
	
}
}