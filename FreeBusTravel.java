class FreeBusTravel {
    int travelId;
    String passengerName;
    String busRoute;
    Aadhaar aadhaar;

   
    FreeBusTravel(int travelId, String passengerName, String busRoute, Aadhaar aadhaar) {
        this.travelId = travelId;
        this.passengerName = passengerName;
        this.busRoute = busRoute;
        this.aadhaar = aadhaar;
    }

    public void getTravelDetails() {
        System.out.println("the travel id is:" + travelId);
        System.out.println("the passenger name is:" + passengerName);
        System.out.println("the bus route is:" + busRoute);
		
		aadhaar.getAadhaarDetails();
	}
	
	public boolean createAadhaar(Aadhaar aadha){
		this.aadhaar=aadha;
		return true;
	}
}