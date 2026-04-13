class PrisonExecutor {

    public static void main(String[] args) {

        Prison prison = new Prison();
        prison.prisonId = 1;
        prison.prisonName = "Central Jail";
       

        Criminal criminal = new Criminal();
        criminal.criminalId = 101;
        criminal.criminalName = "Ravi";
        criminal.crimeType = "Theft";

        prison.criminal = criminal;
        prison.getPrisonDetails();
    }
}