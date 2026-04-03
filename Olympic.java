class Olympic {

    String sportsNames[] = new String[11];
    int index;
    public boolean addSportsName(String sportsName) {
        boolean isSportsNameAdded = false;
        if (sportsName != null && !sportsName.isEmpty()) {

            if (index < sportsNames.length) {   
                sportsNames[index++] = sportsName;
                isSportsNameAdded = true;
            } else {
                System.out.println("the Olympic sport are ");
            }
        } else {
            System.out.println("The array is full");
        }
        return isSportsNameAdded;   
    }

    void getSportName() {

        for (String sportsName:sportsNames) {   
            System.out.println("Olympic sport: " + sportsName);
        }
    }
}