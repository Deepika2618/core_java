class SouthIndia{

     String  airportNames[]= new String[9];
     int index;

     public boolean addAirportNames(String airportName){
     boolean isairportNameadded=false;
        if (index < airportNames.length){
         if (airportName!=null && !airportName.isEmpty()){
		 airportNames[index++]=airportName;
		 isairportNameadded=true;
		 }else{
		 System.out.println("invalid"+airportName);
		 }
		 }else{
		 System.out.println("the array is full");
		 }
		 return isairportNameadded;
}

void getairportName(){
for (String airportName:airportNames)
System.out.println("the airport Names are :"+airportName);
}

}