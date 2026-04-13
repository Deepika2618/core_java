class IPLExecutorTwo{

    public static void main(String[] args) {

        RCB rcb = new RCB();
		
        IPL ipl = new IPL(1,"IPL 2026","TATA",rcb);
        
        rcb.teamId = 18;
        rcb.captain = "Faf du Plessis";
        rcb.homeGround = "Chinnaswamy Stadium";

        ipl.createRcb(rcb);
        ipl.getIPLDetails();
    }
}