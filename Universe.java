class Universe{

String galaxies[]=new String[11];
int index;


public boolean addGalaxy(String galaxy){
    boolean isGalaxyAdded=false;

    if(index < galaxies.length){ 

        if(galaxy != null && !galaxy.isEmpty()){
            galaxies[index++]=galaxy;
            isGalaxyAdded=true;
        }else {System.out.println(galaxy + " is invalid");
		}
    }else{ System.out.println("Universe is full of galaxies.......");
	}
    return isGalaxyAdded;
}


public void getGalaxies(){
    System.out.println("Available galaxies");

    for(String galaxy:galaxies)
        System.out.println("the universe galaxies names are:"+galaxy);
}
}