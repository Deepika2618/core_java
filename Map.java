class Map {
    int mapId;
    String mapName;
    Location location;

    /*Map(int mapId, String mapName, Location location) {
        this.mapId = mapId;
        this.mapName = mapName; 
        this.location = location;
    }
*/
    public void getMapDetails() {
        System.out.println("the map Id is:" + mapId);
        System.out.println("the map Name is:" + mapName);
       

        location.getLocationDetails();
    }

    public boolean createLocation(Location location) {
        this.location = location;
        return true;
    }
}

