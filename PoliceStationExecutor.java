class PoliceStationExecutor {

    public static void main(String[] args) {

        PoliceStation ps = new PoliceStation();
     boolean added=ps.addCase("Theft Case");
        
        added= ps.addCase("Robbery Case");
       added =ps.addCase("Fraud Case");
       added= ps.addCase("Cyber Crime");
       added= ps.addCase("Accident Case");
      added = ps.addCase("Missing Person");
      added = ps.addCase("Assault Case");
      added  =ps.addCase("Murder Case");
       added =ps.addCase("Kidnapping Case");
      added = ps.addCase("Drug Case");
      added = ps.addCase("Domestic Violence");
       added =ps.addCase("Traffic Violation");
       added= ps.addCase("Smuggling Case");
      added = ps.addCase("Forgery Case");
      added = ps.addCase("Arson Case");
      added = ps.addCase("Extortion Case");

        ps.getCases();
    }
}