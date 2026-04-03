class SalonExecutor {

    public static void main(String[] args) {

        Salon sal = new Salon();

        boolean added= sal.addService("Hair Cut");
       added=  sal.addService("Hair Wash");
        added= sal.addService("Hair Coloring");
       added=  sal.addService("Facial");
        added= sal.addService("Manicure");
       added=  sal.addService("Pedicure");
        added= sal.addService("Spa");

        sal.getServices();
    }
}