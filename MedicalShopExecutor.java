class MedicalShopExecutor {

    public static void main(String[] args) {

        MedicalShop ms = new MedicalShop();

        boolean added=ms.addMedicine("Paracetamol");
       added=ms.addMedicine("Ibuprofen");
        added=ms.addMedicine("Aspirin");
       added=ms.addMedicine("Amoxicillin");
       added=ms.addMedicine("Cough Syrup");
       added= ms.addMedicine("Vitamin C");
      added=  ms.addMedicine("Insulin");
      added=  ms.addMedicine("Antacid");
       added= ms.addMedicine("Pain Relief Gel");
      added=  ms.addMedicine("Allergy Tablet");

        ms.getMedicines();
    }
}