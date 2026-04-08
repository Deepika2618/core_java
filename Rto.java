class Rto {

    DrivingLicence licences []= new DrivingLicence[10];
    int index;

    public boolean createLicence(DrivingLicence licence) {

        boolean isLicenceAdded = false;

        boolean isIdValid = false;
        boolean isNameValid = false;
        boolean isAddressValid = false;
        boolean isTypeValid = false;

        if (licence.licenceId > 0) {
            isIdValid = true;
        } else System.out.println(licence.licenceId + " is invalid");

        if (licence.name != null && !licence.name.isEmpty()) {
            isNameValid = true;
        } else System.out.println(licence.name + " is invalid");

        if (licence.address != null && !licence.address.isEmpty()) {
            isAddressValid = true;
        } else System.out.println(licence.address + " is invalid");

        if (licence.type != null && !licence.type.isEmpty()) {
            isTypeValid = true;
        } else System.out.println(licence.type + " is invalid");

    
        if (isIdValid && isNameValid && isAddressValid && isTypeValid) {
            licences[index++] = licence;
            isLicenceAdded = true;
        }
        return isLicenceAdded;
    }

   
    void getLicences() {
        System.out.println("Driving Licences are:");

        for (DrivingLicence dl : licences) {
          
                System.out.println("Licence Id: " + dl.licenceId);
                System.out.println("Name: " + dl.name);
                System.out.println("Address: " + dl.address);
                System.out.println("Type: " + dl.type);
                System.out.println("----------------------");
            
        }
    }
}