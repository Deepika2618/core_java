class Section {

    //int sectionId;
    String sectionName;

    Product products[] = new Product[50];
 
    void getSection() {
		System.out.println("the section name is :"+sectionName);
       for(Product p : products)
			p.getProduct();
		
    }
}