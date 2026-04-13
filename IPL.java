class IPL {
    int iplId;
    String iplName;
    String sponsor;
    RCB rcb;


    IPL(int iplId, String iplName, String sponsor, RCB rcb) {
        this.iplId = iplId;
        this.iplName = iplName;
        this.sponsor = sponsor;
        this.rcb = rcb;
    }

    public void getIPLDetails() {
        System.out.println("the ipl id is:" + iplId);
        System.out.println("the ipl name is:" + iplName);
        System.out.println("the sponsor is:" + sponsor);
		
	rcb.getRCBDetails();
	}
	public boolean createRcb(RCB rcb){
		this.rcb=rcb;
		return true;
		
	}
	}