class CropExecutorTwo {

    public static void main(String[] args) {

        Season s = new Season();
		
        Crop c = new Crop(1,"Rice","Food Crop", s);

        s.seasonId = 101;
        s.seasonName = "Kharif";
        s.duration = "June to October";

        c.createSeason(s);
        c.getCropDetails();
    }
}