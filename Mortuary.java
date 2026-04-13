class Mortuary {
    int mortuaryId;
    String mortuaryName;
    String location;
    DeadBody deadBody;


   /* Mortuary(int mortuaryId, String mortuaryName, String location, DeadBody deadBody) {
        this.mortuaryId = mortuaryId;
        this.mortuaryName = mortuaryName;
        this.location = location;
        this.deadBody = deadBody;
    }*/

    public void getMortuaryDetails() {
        System.out.println("the mortuary id is:" + mortuaryId);
        System.out.println("the mortuary name is:" + mortuaryName);
        System.out.println("the location is:" + location);

		deadBody.getDeadBodyDetails();
		}
		
		public void createDeadBody(DeadBody dead){
			this.deadBody=dead;
			}
		}