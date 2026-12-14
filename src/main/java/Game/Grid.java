package Game;

import java.util.ArrayList;

class Grid extends ArrayList<ArrayList<Cell>> {

	static Grid instance = null;

	int rowsLimit;
	int columnLimit;

	Character player;

	Cell currentPlayerCell;

	private Grid(int i, int j) {

	}

	public static Grid getInstance(int i, int j) {
		if(instance == null)
			instance = new Grid(i, j);
		return instance;
	}
}