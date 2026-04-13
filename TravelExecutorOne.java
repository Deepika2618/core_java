class TravelExecutorOne {

    public static void main(String[] args) {

        FreeBusTravel tr = new FreeBusTravel();
        tr.travelId = 1;
        tr.passengerName = "Deepika";
        tr.busRoute = "Bangalore to Mysore";

        Aadhaar ad = new Aadhaar();
        ad.aadhaarNumber = 123456789012L;
        ad.holderName = "Deepika";
        ad.address = "Bangalore";

        tr.createAadhaar(ad);
        tr.getTravelDetails();
    }
}