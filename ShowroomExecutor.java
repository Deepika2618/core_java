class ShowroomExecutor {

    public static void main(String[] args) {

        Showroom sr = new Showroom();

        boolean added= sr.addManager("Ravi");
        added= sr.addManager("Suresh");
        added= sr.addManager("Mahesh");
        added= sr.addManager("Kiran");
        added= sr.addManager("Arjun");
        added= sr.addManager("Vijay");
        added= sr.addManager("Rahul");
        added= sr.addManager("Manoj");

        sr.getManagers();
    }
}