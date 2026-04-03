class PoliceStation{

String caseNames[]=new String[16];
int index;


public boolean addCase(String caseName){
    boolean isCaseAdded=false;

    if(index < caseNames.length){ 

        if(caseName != null && !caseName.isEmpty()){
            caseNames[index++]=caseName;
            isCaseAdded=true;

        }else System.out.println(caseName + " is invalid");

    }else System.out.println("Police station is full of cases.......");

    return isCaseAdded;
}


public void getCases(){
    System.out.println("Available case names");

    for(String caseName:caseNames)
        System.out.println("the case Names are:"+caseName);
}
}