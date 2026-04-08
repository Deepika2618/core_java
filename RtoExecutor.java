class RtoExecutor {

    public static void main(String[] args) {

        Rto rto = new Rto();

        DrivingLicence d1 = new DrivingLicence();
        d1.licenceId = 1;
        d1.name = "Deepika";
        d1.address = "Bangalore";
        d1.type = "LMV";
        System.out.println(rto.createLicence(d1));

        DrivingLicence d2 = new DrivingLicence();
        d2.licenceId = 2;
        d2.name = "Rahul";
        d2.address = "Mysore";
        d2.type = "HMV";
        System.out.println(rto.createLicence(d2));

        DrivingLicence d3 = new DrivingLicence();
        d3.licenceId = 3;
        d3.name = "Anjali";
        d3.address = "Hubli";
        d3.type = "LMV";
        System.out.println(rto.createLicence(d3));

        DrivingLicence d4 = new DrivingLicence();
        d4.licenceId = 4;
        d4.name = "Kiran";
        d4.address = "Tumkur";
        d4.type = "MCWG";
        System.out.println(rto.createLicence(d4));

        DrivingLicence d5 = new DrivingLicence();
        d5.licenceId = 5;
        d5.name = "Sneha";
        d5.address = "Udupi";
        d5.type = "LMV";
        System.out.println(rto.createLicence(d5));

        DrivingLicence d6 = new DrivingLicence();
        d6.licenceId = 6;
        d6.name = "Arjun";
        d6.address = "Mangalore";
        d6.type = "HMV";
        System.out.println(rto.createLicence(d6));

        DrivingLicence d7 = new DrivingLicence();
        d7.licenceId = 7;
        d7.name = "Pooja";
        d7.address = "Belgaum";
        d7.type = "LMV";
        System.out.println(rto.createLicence(d7));

        DrivingLicence d8 = new DrivingLicence();
        d8.licenceId = 8;
        d8.name = "Ravi";
        d8.address = "Davangere";
        d8.type = "MCWG";
        System.out.println(rto.createLicence(d8));

        DrivingLicence d9 = new DrivingLicence();
        d9.licenceId = 9;
        d9.name = "Meena";
        d9.address = "Shimoga";
        d9.type = "LMV";
        System.out.println(rto.createLicence(d9));

        DrivingLicence d10 = new DrivingLicence();
        d10.licenceId = 10;
        d10.name = "Vikram";
        d10.address = "Chitradurga";
        d10.type = "HMV";
        System.out.println(rto.createLicence(d10));

        
        rto.getLicences();
    }
}