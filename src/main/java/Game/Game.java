package Game;
import java.util.ArrayList;

// ------------only for test---------------
import java.util.Scanner;
//-----------------------------------------

/////////////////////
public class Game{
	public static enum CellEntityType {
		PLAYER,
		VOID,
		ENEMY,
		SANCTUARY,
		PORTAL
	}

	static Scanner scanner = new Scanner(System.in);
	static Grid grid = null;
	static ArrayList<Account> accounts;

	void chooseOption() {

	}


	public static void testEdgesOfMap() {
		grid = Grid.getInstance();
		Scanner scanner = new Scanner(System.in);

		grid.showAdmin();

		System.out.println("Enter player commands:\n0 - exit\nn - moving to north\ne - moving to east\ns - moving to south\nw - moving to west\nAnything else won't work");

		String command = scanner.nextLine();

		while(!command.equals("0")) {
			try{
				switch(command) {
					case "n":
						grid.goNorth();
						System.out.println("Went north");
						break;
					case "e":
						grid.goEast();
						System.out.println("Went east");
						break;
					case "s":
						grid.goSouth();
						System.out.println("Went south");
						break;
					case "w":
						grid.goWest();
						System.out.println("Went west");
						break;
					default:
						System.out.println("Invalid command. try again!");
				}
			}
			catch(ImpossibleMove e){
				System.out.println("Can not go in that direction anymore");
			}

			System.out.println("---------------------------------------");
			grid.showAdmin();
			System.out.println("---------------------------------------");


			System.out.println("Type another command:\n0 - exit\nn - moving to north\ne - moving to east\ns - moving to south\nw - moving to west\nAnything else won't work");
			command = scanner.nextLine();
		}
		System.out.println("---------------------------------------");
		System.out.println("Finished testing");
	}

	public void run() {
		accounts = JsonInput.deserializeAccounts();

		System.out.println("Welcome to League of Warriors");
		System.out.println("Please enter your credentials:");
		System.out.print("Email: ");

		String mail  = scanner.nextLine();

		System.out.print("\nPassword: ");

		String password = scanner.nextLine();

		

	}
	public static void main(String[] args) {
		
	}
}