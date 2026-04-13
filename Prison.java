class Prison {

    int prisonId;
    String prisonName;
    Criminal criminal;

  
    Prison(int prisonId, String prisonName, Criminal criminal) {
        this.prisonId = prisonId;
        this.prisonName = prisonName;
        this.criminal = criminal;
    }
	

    public void getPrisonDetails() {
        System.out.println("the prison id is:" + prisonId);
        System.out.println("the prison name is:" + prisonName);
      
		
	criminal.getCriminalDetails();
	}
	
	public boolean createCriminal(Criminal crim){
		this.criminal=crim;
		return true;
		
	}
	}