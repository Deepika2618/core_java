class HospitalExecutor {

public static void main(String[] args) {

Hospital h1 = new Hospital();
h1.hospitalId = 1;
h1.hospitalName = "Apollo Hospital";

Hospital h2 = new Hospital();
h2.hospitalId = 2;
h2.hospitalName = "Fortis Hospital";

Hospital h3 = new Hospital();
h3.hospitalId = 3;
h3.hospitalName = "Manipal Hospital";

Hospital h4 = new Hospital();
h4.hospitalId = 4;
h4.hospitalName = "Narayana Health";

Hospital h5 = new Hospital();
h5.hospitalId = 5;
h5.hospitalName = "Columbia Asia Hospital";

Hospital h6 = new Hospital();
h6.hospitalId = 6;
h6.hospitalName = "Sparsh Hospital";

Hospital h7 = new Hospital();
h7.hospitalId = 7;
h7.hospitalName = "Aster CMI Hospital";

Hospital h8 = new Hospital();
h8.hospitalId = 8;
h8.hospitalName = "Cloudnine Hospital";

Hospital h9 = new Hospital();
h9.hospitalId = 9;
h9.hospitalName = "Rainbow Hospital";

Hospital h10 = new Hospital();
h10.hospitalId = 10;
h10.hospitalName = "Care Hospital";

Hospital h11 = new Hospital();
h11.hospitalId = 11;
h11.hospitalName = "Global Hospital";

Hospital h12 = new Hospital();
h12.hospitalId = 12;
h12.hospitalName = "Medanta Hospital";

Hospital h13 = new Hospital();
h13.hospitalId = 13;
h13.hospitalName = "AIIMS Hospital";

Hospital h14 = new Hospital();
h14.hospitalId = 14;
h14.hospitalName = "Victoria Hospital";

Hospital h15 = new Hospital();
h15.hospitalId = 15;
h15.hospitalName = "St. John's Hospital";

Hospital hospitals[] = new Hospital[15];

hospitals[0] = h1;
hospitals[1] = h2;
hospitals[2] = h3;
hospitals[3] = h4;
hospitals[4] = h5;
hospitals[5] = h6;
hospitals[6] = h7;
hospitals[7] = h8;
hospitals[8] = h9;
hospitals[9] = h10;
hospitals[10] = h11;
hospitals[11] = h12;
hospitals[12] = h13;
hospitals[13] = h14;
hospitals[14] = h15;

       
for (Hospital hospital : hospitals) {
System.out.println("Hospital ID: " + hospital.hospitalId);
System.out.println("Hospital Name: " + hospital.hospitalName);
           
        }
    }
}


      