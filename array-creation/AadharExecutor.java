class AadharExecutor{

public static void main(String[] any){


Aadhar a1 = new Aadhar();
a1.aadharId = 1;
a1.name = "Deepika";
a1.aadharNumber = 9876545678901L;

Aadhar a2 = new Aadhar();
a2.aadharId = 2;
a2.name = "Rahul";
a2.aadharNumber = 9123456789012L;

Aadhar a3 = new Aadhar();
a3.aadharId = 3;
a3.name = "Sneha";
a3.aadharNumber = 9234567890123L;

Aadhar a4 = new Aadhar();
a4.aadharId = 4;
a4.name = "Kiran";
a4.aadharNumber = 9345678901234L;

Aadhar a5 = new Aadhar();
a5.aadharId = 5;
a5.name = "Anjali";
a5.aadharNumber = 9456789012345L;

Aadhar a6 = new Aadhar();
a6.aadharId = 6;
a6.name = "Vikram";
a6.aadharNumber = 9567890123456L;

Aadhar a7 = new Aadhar();
a7.aadharId = 7;
a7.name = "Pooja";
a7.aadharNumber = 9678901234567L;

Aadhar a8 = new Aadhar();
a8.aadharId = 8;
a8.name = "Arjun";
a8.aadharNumber = 9789012345678L;

Aadhar a9 = new Aadhar();
a9.aadharId = 9;
a9.name = "Meena";
a9.aadharNumber = 9890123456789L;

Aadhar a10 = new Aadhar();
a10.aadharId = 10;
a10.name = "Ravi";
a10.aadharNumber = 9012345678901L;

Aadhar a11 = new Aadhar();
a11.aadharId = 11;
a11.name = "Kavya";
a11.aadharNumber = 9123987654321L;

Aadhar a12 = new Aadhar();
a12.aadharId = 12;
a12.name = "Suresh";
a12.aadharNumber = 9234098765432L;

Aadhar a13 = new Aadhar();
a13.aadharId = 13;
a13.name = "Divya";
a13.aadharNumber = 9345012345678L;

Aadhar a14 = new Aadhar();
a14.aadharId = 14;
a14.name = "Manoj";
a14.aadharNumber = 9456123456789L;

Aadhar a15 = new Aadhar();
a15.aadharId = 15;
a15.name = "Prutvi";
a15.aadharNumber = 9478123400089L;


Aadhar aadhars[]=new Aadhar[15];
aadhars[0]=a1;
aadhars[1]=a2;
aadhars[2]=a3;
aadhars[3]=a4;
aadhars[4]=a5;
aadhars[5]=a6;
aadhars[6]=a7;
aadhars[7]=a8;
aadhars[8]=a9;
aadhars[9]=a10;
aadhars[10]=a11;
aadhars[11]=a12;
aadhars[12]=a13;
aadhars[13]=a14;
aadhars[14]=a15;



for(Aadhar aadhar:aadhars){
System.out.println("the Aadhar Id is:"+aadhar.aadharId);
System.out.println("the Aadhar person name is:"+aadhar.name);
System.out.println("the Aadhar number is:"+aadhar.aadharNumber);

/*System.out.println("the Aadhar Id is:"+a2.aadharId);
System.out.println("the Aadhar person name is:"+a2.name);
System.out.println("the Aadhar number is:"+a2.aadharNumber);

System.out.println("the Aadhar Id is:"+a3.aadharId);
System.out.println("the Aadhar person name is:"+a3.name);
System.out.println("the Aadhar number is:"+a3.aadharNumber);

System.out.println("the Aadhar Id is:"+a4.aadharId);
System.out.println("the Aadhar person name is:"+a4.name);
System.out.println("the Aadhar number is:"+a4.aadharNumber);

System.out.println("the Aadhar Id is:"+a5.aadharId);
System.out.println("the Aadhar person name is:"+a5.name);
System.out.println("the Aadhar number is:"+a5.aadharNumber);

System.out.println("the Aadhar Id is:"+a6.aadharId);
System.out.println("the Aadhar person name is:"+a6.name);
System.out.println("the Aadhar number is:"+a6.aadharNumber);

System.out.println("the Aadhar Id is:"+a7.aadharId);
System.out.println("the Aadhar person name is:"+a7.name);
System.out.println("the Aadhar number is:"+a7.aadharNumber);

System.out.println("the Aadhar Id is:"+a8.aadharId);
System.out.println("the Aadhar person name is:"+a8.name);
System.out.println("the Aadhar number is:"+a8.aadharNumber);

System.out.println("the Aadhar Id is:"+a9.aadharId);
System.out.println("the Aadhar person name is:"+a9.name);
System.out.println("the Aadhar number is:"+a9.aadharNumber);

System.out.println("the Aadhar Id is:"+a10.aadharId);
System.out.println("the Aadhar person name is:"+a10.name);
System.out.println("the Aadhar number is:"+a10.aadharNumber);

System.out.println("the Aadhar Id is:"+a11.aadharId);
System.out.println("the Aadhar person name is:"+a11.name);
System.out.println("the Aadhar number is:"+a11.aadharNumber);

System.out.println("the Aadhar Id is:"+a12.aadharId);
System.out.println("the Aadhar person name is:"+a12.name);
System.out.println("the Aadhar number is:"+a12.aadharNumber);

System.out.println("the Aadhar Id is:"+a13.aadharId);
System.out.println("the Aadhar person name is:"+a13.name);
System.out.println("the Aadhar number is:"+a13.aadharNumber);

System.out.println("the Aadhar Id is:"+a14.aadharId);
System.out.println("the Aadhar person name is:"+a14.name);
System.out.println("the Aadhar number is:"+a14.aadharNumber);

System.out.println("the Aadhar Id is:"+a15.aadharId);
System.out.println("the Aadhar person name is:"+a15.name);
System.out.println("the Aadhar number is:"+a15.aadharNumber);
*/

}
}
}