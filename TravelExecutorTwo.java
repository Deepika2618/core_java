class TravelExecutorTwo {

    public static void main(String[] args) {

	 Aadhaar ad = new Aadhaar();
     FreeBusTravel tr = new FreeBusTravel(1,"Deepika","Bangalore to Mysore",ad);


        ad.aadhaarNumber = 123456789012L;
        ad.holderName = "Deepika";
        ad.address = "Bangalore";

        tr.createAadhaar(ad);
        tr.getTravelDetails();
    }
}