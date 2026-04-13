class IPLExecutorOne {

    public static void main(String[] args) {

        IPL ipl = new IPL();
        ipl.iplId = 1;
        ipl.iplName = "IPL 2026";
        ipl.sponsor = "TATA";

        RCB rcb = new RCB();
        rcb.teamId = 18;
        rcb.captain = "Kohli";
        rcb.homeGround = "Chinnaswamy Stadium";

        ipl.createRcb(rcb);
        ipl.getIPLDetails();
    }
}