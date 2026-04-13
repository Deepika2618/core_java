class GitHubExecutorOne{

public static void main(String[] any){

GitHub g=new GitHub();
g.gitId=1;
g.userName="Deepika";
g.email="deepika@gmail.com";


Repository r=new Repository();
r.repoId=1;
r.repoName="Core-java";


g.createrepo(r);
g.getGitHubDetails();

}
}