class Bangalore{

int pincodes[]=new int[5];
int index;

public boolean addPincode(int pincode){
System.out.println("addPincode is invoked");
boolean isPincodeAdded=false;
if(index<pincodes.length){
if (pincode !=0 && pincode>0){
pincodes[index++]=pincode;
isPincodeAdded=true;
}else
System.out.println("invalid");
}else
	System.out.println("pincode is full");
return isPincodeAdded;
}

public void getPinCode(){
System.out.println("the pincode are");
for (int pincode:pincodes)
System.out.println(pincode);
}
}