class Showroom{

String managerNames[]=new String[8];
int index;


public boolean addManager(String manager){
    boolean isManagerAdded=false;

    if(index < managerNames.length){ 

        if(manager != null && !manager.isEmpty()){
            managerNames[index++]=manager;
            isManagerAdded=true;

        }else System.out.println(manager + " is invalid");

    }else System.out.println("Showroom is full of managers.......");

    return isManagerAdded;
}


public void getManagers(){
    System.out.println("Available manager names");

    for(String manager:managerNames)
        System.out.println("the Manager Names are:"+manager);
}
}