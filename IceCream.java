class IceCream {
    int iceCreamId;
    String brand;
    double price;
    Flavor flavor;


    IceCream(int iceCreamId, String brand, double price, Flavor flavor) {
        this.iceCreamId = iceCreamId;
        this.brand = brand;
        this.price = price;
        this.flavor = flavor;
    }

    public void getIceCreamDetails() {
        System.out.println("the icecream id is:" + iceCreamId);
        System.out.println("the brand is:" + brand);
        System.out.println("the price is:" + price);
		
	flavor.getFlavorDetails();
	}
	
	public boolean createflavor(Flavor fla){
		this.flavor=fla;
		return true;
		
	}
	}