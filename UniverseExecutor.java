class UniverseExecutor {

    public static void main(String[] args) {

        Universe uni = new Universe();

        boolean added = uni.addGalaxy("Milky Way");
        added = uni.addGalaxy("Andromeda");
        added = uni.addGalaxy("Triangulum");
       added =  uni.addGalaxy("Whirlpool");
       added =  uni.addGalaxy("Sombrero");
        added = uni.addGalaxy("Pinwheel");
        added = uni.addGalaxy("Cartwheel");
        added = uni.addGalaxy("Black Eye");
        added = uni.addGalaxy("Cigar Galaxy");
       added =  uni.addGalaxy("Sunflower Galaxy");
       added =  uni.addGalaxy("Large Magellanic Cloud");

        uni.getGalaxies();
    }
}