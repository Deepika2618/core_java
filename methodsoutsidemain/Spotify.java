class Spotify {

    static String spotifyCategories[] = {"Romantic Songs","Workout Beats", "Chill Vibes","Party Hits",  "Old Classics", "90s Hits","Latest Releases","Lo-fi Study","Focus Music", "Travel Songs","Morning Motivation","Kannada Hits","Rainy Day Mood"};

    public static void getSpotifyCategories() {
        System.out.println("start get spotify categories");
        for (String category : spotifyCategories) {
            System.out.println(category);
        }
        System.out.println("end of the data");
    }
}

