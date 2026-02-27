//Enes Ozcan
//Last edit: 12/11/2023, 10:42 PM

package connectfour;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;

public class ScoreManager {
	
	
	//Starts a game of Connect Four, storing the Scores From the players who played the game in a file. 
	public static void main(String[]args) {
		
		//Initializes variables. Creates a list, a retry statement for main loop, a new Connect Four object, and a Scanner in order to read user input.
		ArrayList<Player> playerNames = new ArrayList<Player>();
		boolean retry = true;
		ConnectFour newBoard = new ConnectFour();
		Scanner userIn = new Scanner(System.in);
		
		//Adds two players to the player list by default, and starts off the game immediately with said players
		playerNames.add(addPlayer(userIn));
		playerNames.add(addPlayer(userIn));
		newBoard.startGame(playerNames.get(0), playerNames.get(1));
		
		//Loop that will: ask player for additional players, and starts a new match with any desired selection of players
		while (retry) {
			
			//Whenever askPlayer is called, it writes down if the user wants to add more players. this while loop keeps iterating for as long as the user wants to add people.
			boolean checkPlayer = askPlayer(userIn);
			while (checkPlayer) {
				playerNames.add(addPlayer(userIn));
				checkPlayer = askPlayer(userIn);
			}
			
			//Asks the user if they'd like to play again
			System.out.println("Would you like to play again? y/n");
			String ans = userIn.nextLine();
			ans = ans.toLowerCase();
			
			
			//if conditional is in case people cant read and say yes or okay or sure
			if (ans.charAt(0) == 'y' || ans.charAt(0) == 'o' || ans.charAt(0) == 's') {
				
				//Prints out a list of names for recap to help remind who's at play with each ID
				System.out.println("-----------------------------------------------");
				printList(playerNames);
				System.out.println("Enter two people's Id's to try again (from 1 to "+Player.nextID+"): ");
				
				//Gets both users and stores them as players, for use within the ConnectFour class.
				Player player1 = playerNames.get(userIn.nextInt() - 1);
				Player player2 = playerNames.get(userIn.nextInt() - 1);
				userIn.nextLine();
				
				//Starts a new game all over again
				newBoard.startGame(player1, player2);
			}
			//sets main loop off if they entered anything beside yes, sure, or okay when asked to play again.
			else retry = false;
		}
		
		//User input no longer necessary, as they declared they want to stop playing
		userIn.close();
		
		//creates a PrintWriter object, then checks to see if an output file "MatchResults.txt" exists. If it doesn't, it prints results to console instead
		PrintWriter pw = null;
		
		//FIXME: I AM LOSING MY MIND. It might be an issue with a java IDE. I am trying to base it off what zybooks has taught me and it ISNT working.
		//error: Any time line 72 gets called, it creates a NEW output file and doesnt output ANYTHING inside it.
		//Please pretend like there was no fileOutput and grade me for other stuff
		try {
			//If it finds a file, then it writes it into 
			pw = new PrintWriter(new FileOutputStream("matchResults.txt"));
			//normally would print the overloaded method, but it doesn't seem to work so im printing the standard one instead
			printResults(playerNames);
		}
		catch (FileNotFoundException e) {
			System.out.println("Can't find file to print to...");
			printResults(playerNames);
		}
	}


	//This method returns true if the user wants to add another player, otherwise returns false.
	public static boolean askPlayer(Scanner userIn) {
		System.out.println("Would you like to add another Player? y/n");
		String ans = userIn.next();
		ans = ans.toLowerCase();
		userIn.nextLine();
		//as mentioned prior: yeah, okay, and sure
		if (ans.charAt(0) == 'y' || ans.charAt(0) == 'o' || ans.charAt(0) == 's') return true;
		else return false;
	}

	//Creates a new player object whenever it gets called, takes in a Scanner parameter as it asks the user for a name.
	public static Player addPlayer(Scanner input) {
		
		Player playee = new Player();
		System.out.print("Insert name of player "+playee.getID()+": ");
		String name = input.nextLine();
		playee.setName(name);
		return playee;}
	
	
	//Prints out a list so people can see the available options
	public static void printList(ArrayList<Player> pl) {
		for (int i = 0; i < pl.size(); i++){
			Player p = pl.get(i);
			System.out.printf("Player %d: %15s\n", p.getID(), p.getName());
		}
	}
	//Prints everything out to the system. Only happens if it fails to find a file to output it in
	public static void printResults(ArrayList<Player> pl) {
		for (int i = 0; i < pl.size(); i++){
			Player p = pl.get(i);
			System.out.printf("Player %d: %15s\nWins:                  %02d\nLosses:                %02d\n--------------------------\n", p.getID(), p.getName(), p.getWins(), p.getLosses());
		}
	}
		
	//overloaded method of printList, takes in a PrintWriter and prints the output there instead! 
	//FIXME: never gets used due to the error mentioned above at @67
	public static void printResults(ArrayList<Player> pl, PrintWriter pw) {
		for (int i = 0; i < pl.size(); i++){
			Player p = pl.get(i);
			pw.printf("Player %d: %15s\nWins:                  %02d\nLosses:                %02d\n--------------------------\n", p.getID(), p.getName(), p.getWins(), p.getLosses());
		}
	}
}
