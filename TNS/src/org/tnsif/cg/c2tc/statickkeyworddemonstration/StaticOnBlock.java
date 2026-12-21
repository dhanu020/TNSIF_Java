package org.tnsif.cg.c2tc.statickkeyworddemonstration;

class LudoApp
{
	static int maxPlayer;
	static int tokenperperson;
	String playerName;
	
	//staticBlock
	
	static {
		maxPlayer=4;
		tokenperperson=4;
		System.out.println(" Static block : ludo rules loaded");
		System.out.println("-----------");
		
	}
	LudoApp(String playerName)
	{
		this.playerName=playerName;
		System.out.println("Constructor :"+ playerName +" joined");
		
	}
	void showPlayer()
	{
		
		System.out.println(playerName +" has "+tokenperperson +" tokens");
		
	}
}

public class StaticOnBlock {

	public static void main(String[] args) {
		LudoApp ludo1=new LudoApp("Ravi");
		LudoApp ludo2=new LudoApp("Meena");
		
		ludo1.showPlayer();
		ludo2.showPlayer();
		System.out.println("-----------");
		System.out.println("Max players :"+LudoApp.maxPlayer);
	}

}

