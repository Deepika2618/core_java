class PhoneExecutor{


public static void main(String[]any){

Phone phonee1=new Phone() ;
phonee1.phoneId=1;
phonee1.phoneLentgh=19;
phonee1.phoneName="vivo";
phonee1.price=10000;

Simmm simm1=new Simmm();
simm1.simId=1;
simm1.simPrice=500;
simm1.simName="idea";
simm1.number=9865432108l;

phonee1.simmm=simm1;
phonee1.getPhoneDetalis();

Phone phonee2=new Phone() ;
phonee2.phoneId=2;
phonee2.phoneLentgh=20;
phonee2.phoneName="oopo";
phonee2.price=15000;

Simmm simm2=new Simmm();
simm2.simId=3;
simm2.simPrice=600;
simm2.simName="jio";
simm2.number=98654567848l;

phonee2.simmm=simm2;
phonee2.getPhoneDetalis();



}
}

