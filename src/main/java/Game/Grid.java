package Game;

import java.util.ArrayList;
import java.util.Random;
import java.util.random.*;
import static Game.Game.CellEntityType.*;
// import 
class Grid extends ArrayList<ArrayList<Cell>> {

	static Grid grid = null;

	static Random random = new Random();
	static int rowsLimit = random.nextInt(3, 11);
	static int columnsLimit = random.nextInt(3, 11);

	Character player;

	Cell currentPlayerCell;

	private Grid(int rows, int columns) {
		super();

		for(int i = 0; i < rows; ++i) {
			this.add(new ArrayList<Cell>());
		}

		// number of sanctuaries = 2/9 * area
		// number of enemies = 4/9 * area
		// number of portals = 1;
		// number of players = 1;
		
		int area = rows * columns;

		int numberOfSanctuaries = random.nextInt((int)(2.0 / 9 * area), (int)(3.0 / 9 * area));
		int numberOfEnemies = random.nextInt((int)(4.0 / 9 * area), (int)(5.0 / 9 * area));

		for(int i = 0; i < rows; ++i) {
			for(int j = 0; j < columns; ++j) {
				this.get(i).add(new Cell(VOID, i, j));
			}
		}

		// randomizare

		// Randomizare player
		int player_row = random.nextInt(rows);
		int player_column = random.nextInt(columns);

		this.get(player_row).get(player_column).type = PLAYER;
		currentPlayerCell = this.get(player_row).get(player_column);

		// Randomizare portal
		boolean generate_portal = false;

		while(!generate_portal) {
			int portal_row = random.nextInt(rows);
			int portal_column = random.nextInt(columns);

			if(this.get(portal_row).get(portal_column).type == VOID){
				this.get(portal_row).get(portal_column).type = PORTAL;
				generate_portal = true;
			}
		}

		// Randomizare enemies
		for(int i = 0; i < numberOfEnemies; ++i) {
			boolean generate_enemy = false;

			while(!generate_enemy) {
				int enemy_row = random.nextInt(rows);
				int enemy_column = random.nextInt(columns);

				if(this.get(enemy_row).get(enemy_column).type == VOID){
					this.get(enemy_row).get(enemy_column).type = ENEMY;
					generate_enemy = true;
				}
			}
		}
		// Randomizare sanctuaries
		for(int i = 0; i < numberOfSanctuaries; ++i) {
			boolean generate_sanctuary = false;

			while(!generate_sanctuary) {
				int sanctuary_row = random.nextInt(rows);
				int sanctuary_column = random.nextInt(columns);

				if(this.get(sanctuary_row).get(sanctuary_column).type == VOID){
					this.get(sanctuary_row).get(sanctuary_column).type = SANCTUARY;
					generate_sanctuary = true;
				}
			}
		}

		System.out.println("Finished generating the map");
	}

	public static Grid getInstance() {
		if(grid == null)
			grid = new Grid(rowsLimit, columnsLimit);
		return grid;
	}

	void battleEnemy() {
		
	}

	public void goNorth() throws ImpossibleMove {
		if(currentPlayerCell.rowIndex == 0)
			throw new ImpossibleMove("The character can not go in the north.");
		grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).type = VOID;

		--currentPlayerCell.rowIndex;

		if(grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).type == ENEMY)
			battleEnemy();

		grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).type = PLAYER;

		grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).visited = true;
	}

	public void goSouth() throws ImpossibleMove {
		if(currentPlayerCell.rowIndex == rowsLimit - 1)
			throw new ImpossibleMove("The character can not go in south.");

		grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).type = VOID;

		++currentPlayerCell.rowIndex;

		if(grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).type == ENEMY)
			battleEnemy();

		grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).type = PLAYER;

		grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).visited = true;
	}

	public void goEast() throws ImpossibleMove {
		if(currentPlayerCell.columnIndex == columnsLimit - 1)
			throw new ImpossibleMove("The character can not go in east.");

		grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).type = VOID;

		++currentPlayerCell.columnIndex;

		if(grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).type == ENEMY)
			battleEnemy();

		grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).type = PLAYER;

		grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).visited = true;
	}

	public void goWest() throws ImpossibleMove {
		if(currentPlayerCell.columnIndex == 0)
			throw new ImpossibleMove("The character can not go in west.");

		grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).type = VOID;

		--currentPlayerCell.columnIndex;

		if(grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).type == ENEMY)
			battleEnemy();

		grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).type = PLAYER;

		grid.get(currentPlayerCell.rowIndex).get(currentPlayerCell.columnIndex).visited = true;
	}

	public void showPlayerMap() {
		for(int i = 0; i < rowsLimit; ++i) {
			for(int j = 0; j < columnsLimit; ++j) {
				if(grid.get(i).get(j).type == PLAYER)
					System.out.print("P ");
				else {
					if(grid.get(i).get(j).visited == true)
						System.out.print("V ");
					else
						System.out.print("N ");
				}
			}
			System.out.println();
		}
	}

	public void showAdmin() {
		for(int i = 0; i < rowsLimit; ++i) {
			for(int j = 0; j < columnsLimit; ++j) {
				switch(grid.get(i).get(j).type){
					case PLAYER:
						System.out.print("P ");
						break;
					case SANCTUARY:
						System.out.print("S ");
						break;
					case ENEMY:
						System.out.print("E ");
						break;
					case PORTAL:
						System.out.print("O ");
						break;
					default:	// empty cell
						System.out.print("V ");
				}
			}
			System.out.println();
		}
	}

}