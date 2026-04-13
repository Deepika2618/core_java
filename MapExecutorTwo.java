class MapExecutorTwo {

    public static void main(String[] any) {

        Location loc = new Location();
        Map map = new Map(1, "Google Map", loc);

        loc.locationId = 1;
        loc.locationName = "Bangalore";
        loc.locationCountry = "India";

        map.createLocation(loc);

        map.getMapDetails();
    }
}