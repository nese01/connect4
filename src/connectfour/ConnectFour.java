package connectfour;
import java.util.Scanner;
import java.util.InputMismatchException;

public class ConnectFour {
	
	char[][] board;
	boolean gameEnd;
	
	Scanner userIn = new Scanner(System.in);
	
	
	public ConnectFour() {
		 board = new char[6][7];
		 gameEnd = false;
	}
	
	public void startGame(Player person1, Player person2){
		
		for(int i = 0; i < 6; i++) {
			for(int j = 0; j < 7; j++) {
				board[i][j] = 'X';
			}
		}
		gameEnd = false;
		int turnCount = 0;
		while (!gameEnd) {
			printBoard();
			playerturn(person1, 'R');
			turnCount++;
			if (gameEnd) {printBoard(); System.out.println(person1.getName()+" Wins!"); person1.addWin(); person2.addLoss(); break;}
			printBoard();
			playerturn(person2, 'B');
			turnCount++;
			if (gameEnd) {printBoard(); System.out.println(person2.getName()+" Wins!"); person2.addWin(); person1.addLoss(); break;}
			if (turnCount == 42) {System.out.println("Game ends in a Tie. No one wins..."); gameEnd = true;}
		}	
	}
	
			
	public void playerturn(Player person, char piece) {
		System.out.println("It is now "+person.getName()+"'s turn");
		System.out.print("Choose a column: ");
		int column = 0;
		
		boolean errors;
		
		//Checks to make sure there is an int input, and makes certain that if they select a row that's filled that they have to try another row.
		do {
			errors = false;
			try {
				column = userIn.nextInt();
				if (column < 1) column = 1;
				else if (column > 7) column = 7;
			}
			catch (InputMismatchException e) {
				System.out.print("Not a number, try again: "); 
				userIn.nextLine();
				errors = true;
			}
			
			if (board[0][column-1] != 'X') {errors = true; System.out.println("Top row is filled, try another row");}
		} while (errors);
		
		int row = placePiece(column, piece);
		
		gameEnd = checkWin(row, column, piece);
		System.out.println();
		
		
	}
	
	public void printBoard() {
		for(char[] valRow: board) {
			for (char item: valRow) {
				System.out.print(item+" ");
			}
			System.out.println();
		}
	}
	
	private int placePiece(int column, char piece) {
		
		for(int i = 5; i >= 0; i--) {
			if (board[i][column-1] == 'X') {board[i][column-1] = piece; return i;}
		}
		//It realistically should never reach this point.
		return -1;
	}
	
	//Checks all possibilities for a win
	private boolean checkWin(int r, int c, char p) {
		if (checkVertical(c, p) || checkHorizontal(r, p) || checkDiagonal(p) || checkDiagonal2(p)) {
			return true;
		}
		else return false;
	}
	
	//returns true if four in a row of the player's turn matches in the column that they placed their piece in
	private boolean checkVertical(int c, char p) {
		for (int i = 0; i < 3; i++) {
			if (board[i][c-1] == p && board[i+1][c-1] == p && board[i+2][c-1] == p && board[i+3][c-1] == p) return true;
		}
		return false;
	}
	
	//returns true if four in a row of the player's turn matches within the recently placed row
	private boolean checkHorizontal(int r, char p) {
		for (int i = 0; i < 4; i++) {
			if (board[r][i] == p && board[r][i+1] == p && board[r][i+2] == p && board[r][i+3] == p) return true;
		}
		return false;
	}
	
	//FIXME: I know I can make the diagonals more efficient with recently placed row and column, but nested loops are going to be the death of me. ugh.
	//returns true if four in a row is matched with the recent player's character within a \ diagonal
	private boolean checkDiagonal(char p) {
		for(int i = 3; i < 6; i++) {
			for (int j = 0; j < 4; j++) {
				if (board[i][j] == p && board[i-1][j+1] == p && board[i-2][j+2] == p && board[i-3][j+3] == p) return true;
			}
		}
		return false;
	}
	
	//returns true if four in a row is matched with the recent player's character within a / diagonal
	private boolean checkDiagonal2(char p) {
		for(int i = 3; i < 6; i++) {
			for (int j = 3; j < 7; j++) {
				if (board[i][j] == p && board[i-1][j-1] == p && board[i-2][j-2] == p && board[i-3][j-3] == p) return true;
			}
		}
		return false;
	}
}
