class Spotify{

String artistNames[]=new String[10];
int index;


public boolean addArtist(String artist){
    boolean isArtistAdded=false;

    if(index < artistNames.length){ //if the array length is exceed

        if(artist != null && !artist.isEmpty()){
            artistNames[index++]=artist;
            isArtistAdded=true;

        }else System.out.println(artist + " is invalid");

    }else System.out.println("Spotify is full of artists.......");

    return isArtistAdded;
}


public void getArtists(){
    System.out.println("Available artist names");

    for(String artist:artistNames)
        System.out.println("the artist names are :"+artist);
}
}