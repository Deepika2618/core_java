class HouseExecutor{

public static void main(String [] any){
House game=new House();
boolean added=game.addIndoorGame("Kabbadi");
System.out.println(added);

added=game.addIndoorGame("Cricket");

added=game.addIndoorGame("Kho Kho");

added=game.addIndoorGame("Badminton");

added=game.addIndoorGame("FootBall");
added=game.addIndoorGame("Volly Ball");
added=game.addIndoorGame("Volly Ball");
game.getIndoorGameAdded();
}
}