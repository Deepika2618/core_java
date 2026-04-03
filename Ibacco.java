class Ibacco{

String iceCreams[]=new String[9];
int index;

//crud operation 
//create method
public boolean addIceCream(String iceCream){
	boolean isIceCreamAdded=false;
	if(index < iceCreams.length){
	if (iceCream !=null && !iceCream . isEmpty()){
		iceCreams[index++]=iceCream;
		isIceCreamAdded=true;
	}else System.out.println(iceCream+"is invalid");
}else System.out.println(iceCream+"Ibacco is full is IceCream .......");
return isIceCreamAdded;

}
public void getIceCream(){
	System.out.println("avilable Ice creams");
	for (String iceCream:iceCreams)
		System.out.println(iceCream);
	
}
}