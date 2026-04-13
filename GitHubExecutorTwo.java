class GitHubExecutorTwo{

public static void main(String[] any){


Repository r=new Repository();
GitHub g=new GitHub(1,"Deepika","deepu@gmail.com",r);

r.repoId=1;
r.repoName="Core-java";


g.createrepo(r);
g.getGitHubDetails();

}
}