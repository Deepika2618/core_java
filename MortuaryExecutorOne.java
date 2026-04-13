class MortuaryExecutorOne {

    public static void main(String[] args) {
	
	Mortuary m = new Mortuary();
    m.mortuaryId = 1;
    m.mortuaryName = "City Mortuary";
    m.location = "Bangalore";

    DeadBody b = new DeadBody();
    b.bodyId = 101;
    b.personName = "Ram";
    b.causeOfDeath = "Accident";

        m.createDeadBody(b);
        m.getMortuaryDetails();
    }
}