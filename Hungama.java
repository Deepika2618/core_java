class Hungama{

String showNames[]=new String[14];
int index;


public boolean addShow(String show){
    boolean isShowAdded=false;

    if(index < showNames.length){ 

        if(show != null && !show.isEmpty()){
            showNames[index++]=show;
            isShowAdded=true;

        }else System.out.println(show + " is invalid");

    }else System.out.println("Hungama is full of shows.......");

    return isShowAdded;
}


public void getShows(){
    System.out.println("Available show names");

    for(String show:showNames)
        System.out.println("the show are:"+show);
}
}