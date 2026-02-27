package connectfour;

public class Player {
	public static int nextID;
	private String name;
	private int scoreWins;
	private int scoreLosses;
	private int pID;
	
	public Player() {
		scoreLosses = 0;
		scoreWins = 0;
		pID = ++nextID;
		name = "";
	}
	
	public void setName(String inName) {
		name = inName;
	}
	
	public void addLoss() {
		scoreLosses++;
	}
	
	public void addWin() {
		scoreWins++;
	}
	
	public int getWins() {
		return scoreWins;
	}
	
	public int getLosses() {
		return scoreLosses;
	}
	
	public int getID() {
		return pID;
	}
	
	public String getName() {
		return name;
	}
}
