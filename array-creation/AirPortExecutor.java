class AirPortExecutor{

public static void main(String[] any){

AirPort air1=new AirPort();
air1.airportId=1;
air1.airportName="Indira Gandhi International Airport";
air1.airportLocation="New Delhi";

AirPort air2=new AirPort();
air2.airportId=2;
air2.airportName="Chhatrapati Shivaji Maharaj International Airport";
air2.airportLocation="Mumbai";

AirPort air3=new AirPort();
air3.airportId=3;
air3.airportName="Kempegowda International Airport";
air3.airportLocation="Bengaluru";

AirPort air4=new AirPort();
air4.airportId=4;
air4.airportName="Rajiv Gandhi International Airport";
air4.airportLocation="Hyderabad";

AirPort air5=new AirPort();
air5.airportId=5;
air5.airportName="Chennai International Airport";
air5.airportLocation="Chennai";

AirPort air6=new AirPort();
air6.airportId=6;
air6.airportName="Dubai International Airport";
air6.airportLocation="Dubai";

AirPort air7=new AirPort();
air7.airportId=7;
air7.airportName="Heathrow Airport";
air7.airportLocation="London";

AirPort air8=new AirPort();
air8.airportId=8;
air8.airportName="John F. Kennedy International Airport";
air8.airportLocation="New York City";

AirPort air9=new AirPort();
air9.airportId=9;
air9.airportName="Singapore Changi Airport";
air9.airportLocation="Singapore";

AirPort air10=new AirPort();
air10.airportId=10;
air10.airportName="Los Angeles International Airport ";
air10.airportLocation="Los Angeles,";

AirPort air11=new AirPort();
air11.airportId=11;
air11.airportName="Hamad International Airport";
air11.airportLocation="Doha";

AirPort air12=new AirPort();
air12.airportId=12;
air12.airportName="Frankfurt Airport";
air12.airportLocation="Frankfurt";

AirPort air13=new AirPort();
air13.airportId=13;
air13.airportName="Tokyo Haneda Airport";
air13.airportLocation="Tokyo";

AirPort air14=new AirPort();
air14.airportId=14;
air14.airportName="Sydney Kingsford Smith Airport";
air14.airportLocation="Sydney";

AirPort air15=new AirPort();
air15.airportId=15;
air15.airportName="Toronto Pearson International Airport";
air15.airportLocation="Toronto";

AirPort airs[]=new AirPort[15];
airs[0]=air1;
airs[1]=air2;
airs[2]=air3;
airs[3]=air3;
airs[4]=air5;
airs[5]=air6;
airs[6]=air7;
airs[7]=air8;
airs[8]=air9;
airs[9]=air10;
airs[10]=air11;
airs[11]=air12;
airs[12]=air13;
airs[13]=air14;
airs[14]=air15;


for(AirPort airport:airs){
System.out.println("the AirPort Id is:"+airport.airportId);
System.out.println("the Airport Name is :"+ airport.airportName);
System.out.println("the Airport Location is:"+airport.airportLocation);

}
}
}