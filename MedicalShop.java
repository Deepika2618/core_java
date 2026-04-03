class MedicalShop{

String medicineNames[]=new String[10];
int index;


public boolean addMedicine(String medicine){
    boolean isMedicineAdded=false;

    if(index < medicineNames.length){ //if the array length is exceed

        if(medicine != null && !medicine.isEmpty()){
            medicineNames[index++]=medicine;
            isMedicineAdded=true;

        }else System.out.println(medicine + " is invalid");

    }else System.out.println("Medical shop is full of medicines.......");

    return isMedicineAdded;
}

public void getMedicines(){
    System.out.println("Available medicine names");

    for(String medicine:medicineNames)
        System.out.println("the medicine name are:"+medicine);
}
}