class PrisonExecutorTwo{

    public static void main(String[] args) {


     Criminal criminal = new Criminal();
	 
     Prison prison = new Prison(1,"Ram",criminal);
    
       
     criminal.criminalId = 101;
     criminal.criminalName = "Ravi";
     criminal.crimeType = "Theft";

     prison.createCriminal(criminal);
     prison.getPrisonDetails();
    }
}