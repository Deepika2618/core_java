class GitHub{

    int gitId;
    String userName;
    String email;
    Repository repository;
	
	
GitHub(int gitId,String userName,String email, Repository repository){
	
	this.gitId=gitId;
	this.userName=userName;
	this.email=email;
	
}
	 public void getGitHubDetails() {
        System.out.println("the github id is:" + gitId);
        System.out.println("the username is:" + userName);
        System.out.println("the email is:" + email);
		
 repository.getRepositoryDetails();
 }
 
 public boolean createrepo(Repository repo){
	 this.repository=repo;
	 return true;
	 
 }
 }