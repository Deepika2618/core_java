class DigitalZone {

    String laptopBrands[] = new String[8];
    int index;

    public boolean addLaptopBrand(String brand) {

        boolean isAdded = false;
if (index < laptopBrands.length) {
 if (brand != null && !brand.isEmpty()) {
laptopBrands[index++] = brand;
                isAdded = true;
            } else {
      System.out.println("Array is full");
            }
        } else {
     System.out.println("Invalid brand");
        }
        return isAdded;
    }   

    void getLaptopBrands() {

        for(String laptopBrand:laptopBrands) {  
            System.out.println("Laptop Brand: " + laptopBrand);
        }
    }
}