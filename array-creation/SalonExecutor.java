class SalonExecutor {

    public static void main(String[] args) {

        SalonService s1 = new SalonService();
        s1.serviceId = 1;
        s1.serviceName = "Haircut";

        SalonService s2 = new SalonService();
        s2.serviceId = 2;
        s2.serviceName = "Hair Styling";

        SalonService s3 = new SalonService();
        s3.serviceId = 3;
        s3.serviceName = "Hair Coloring";

        SalonService s4 = new SalonService();
        s4.serviceId = 4;
        s4.serviceName = "Hair Spa";

        SalonService s5 = new SalonService();
        s5.serviceId = 5;
        s5.serviceName = "Facial";

        SalonService s6 = new SalonService();
        s6.serviceId = 6;
        s6.serviceName = "Cleanup";

        SalonService s7 = new SalonService();
        s7.serviceId = 7;
        s7.serviceName = "Manicure";

        SalonService s8 = new SalonService();
        s8.serviceId = 8;
        s8.serviceName = "Pedicure";

        SalonService s9 = new SalonService();
        s9.serviceId = 9;
        s9.serviceName = "Waxing";

        SalonService s10 = new SalonService();
        s10.serviceId = 10;
        s10.serviceName = "Threading";

        SalonService s11 = new SalonService();
        s11.serviceId = 11;
        s11.serviceName = "Makeup";

        SalonService s12 = new SalonService();
        s12.serviceId = 12;
        s12.serviceName = "Bridal Makeup";

        SalonService s13 = new SalonService();
        s13.serviceId = 13;
        s13.serviceName = "Hair Straightening";

        SalonService s14 = new SalonService();
        s14.serviceId = 14;
        s14.serviceName = "Hair Smoothening";

        SalonService s15 = new SalonService();
        s15.serviceId = 15;
        s15.serviceName = "Head Massage";


        SalonService services[] = new SalonService[15];
        services[0] = s1;
        services[1] = s2;
        services[2] = s3;
        services[3] = s4;
        services[4] = s5;
        services[5] = s6;
        services[6] = s7;
        services[7] = s8;
        services[8] = s9;
        services[9] = s10;
        services[10] = s11;
        services[11] = s12;
        services[12] = s13;
        services[13] = s14;
        services[14] = s15;

  
        for (SalonService service : services) {
            System.out.println("Service ID: " + service.serviceId);
            System.out.println("Service Name: " + service.serviceName);
        }
    }
}



