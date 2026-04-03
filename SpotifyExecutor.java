class SpotifyExecutor {

    public static void main(String[] args) {

        Spotify sp = new Spotify();

        boolean added= sp.addArtist("Arijit Singh");
     added= sp.addArtist("Shreya Ghoshal");
      added= sp.addArtist("Neha Kakkar");
     added= sp.addArtist("Armaan Malik");
      added= sp.addArtist("Sonu Nigam");
       added= sp.addArtist("Atif Aslam");
       added= sp.addArtist("Sid Sriram");
       added= sp.addArtist("Anirudh");
       added= sp.addArtist("Badshah");
       added= sp.addArtist("Darshan Raval");

        sp.getArtists();
    }
}