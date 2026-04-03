class Course{

String technologyNames[]=new String[15];
int index;

public boolean addTechnology(String technology){
    boolean isTechnologyAdded=false;

    if(index < technologyNames.length){ 

        if(technology != null && !technology.isEmpty()){
            technologyNames[index++]=technology;
            isTechnologyAdded=true;

        }else System.out.println(technology + " is invalid");

    }else System.out.println("Course is full of technologies.......");

    return isTechnologyAdded;
}


public void getTechnologies(){
    System.out.println("Available technology names");

    for(String technology:technologyNames)
        System.out.println("the tech are:"+technology);
}
}