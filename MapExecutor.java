class MapExecutor {

    public static void main(String[] any) {

    Map map = new Map();
    map.mapId = 1;
    map.mapName = "Google Map";

    Location loc = new Location();
    loc.locationId = 1;
    loc.locationName = "Bangalore";

    map.location = loc;

    map.getMapDetails();
    }
}