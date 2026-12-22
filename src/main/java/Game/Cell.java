package Game;

class Cell {
	int rowIndex;
	int columnIndex;

	Game.CellEntityType type;

	boolean visited;

	public Cell(Game.CellEntityType type, int rowIndex, int columnIndex) {
		this.rowIndex = rowIndex;
		this.columnIndex = columnIndex;

		this.type = type;

		switch(type) {
			case PLAYER:
				visited = true;
				break;
			default:
				visited = false;
		}
	}
}