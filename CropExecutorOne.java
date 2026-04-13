class CropExecutorOne {

    public static void main(String[] args) {

        Crop c = new Crop();
        c.cropId = 1;
        c.cropName = "Rice";
        c.cropType = "Food Crop";

        Season s = new Season();
        s.seasonId = 101;
        s.seasonName = "Kharif";
        s.duration = "June to October";

        c.createSeason(s);
        c.getCropDetails();
    }
}