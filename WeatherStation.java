class WeatherStation{

String tempReadings[]=new String[17];
int index;

public boolean addTemperature(String temp){
    boolean isTempAdded=false;

    if(index < tempReadings.length){ 

        if(temp != null && !temp.isEmpty()){
            tempReadings[index++]=temp;
            isTempAdded=true;

        }else System.out.println(temp + " is invalid");

    }else System.out.println("Weather station is full of temperature readings.......");

    return isTempAdded;
}

public void getTemperatures(){
    System.out.println("Available temperature readings");

    for(String temp:tempReadings)
        System.out.println("the Weather Station Temperature:"+ temp);
}
}