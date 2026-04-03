class TripExecutor {

    public static void main(String[] args) {

        Trip trip = new Trip();

       boolean added= trip.addPlace("Bangalore");
       added= trip.addPlace("Mysore");
       added= trip.addPlace("Ooty");
       added= trip.addPlace("Coorg");
       added= trip.addPlace("Goa");
       added= trip.addPlace("Hyderabad");
       added= trip.addPlace("Chennai");
       added= trip.addPlace("Mumbai");
       added= trip.addPlace("Delhi");
       added= trip.addPlace("Jaipur");
       added= trip.addPlace("Kolkata");
       added= trip.addPlace("Kerala");
       added= trip.addPlace("Manali");

        trip.getPlaces();
    }
}