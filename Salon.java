class Salon{

String services[]=new String[7];
int index;


public boolean addService(String service){
    boolean isServiceAdded=false;

    if(index < services.length){ 

        if(service != null && !service.isEmpty()){
            services[index++]=service;
            isServiceAdded=true;

        }else System.out.println(service + " is invalid");

    }else System.out.println("Salon is full of services.......");

    return isServiceAdded;
}


public void getServices(){
    System.out.println("Available services");

    for(String service:services)
        System.out.println("the service are:"+service);
}
}