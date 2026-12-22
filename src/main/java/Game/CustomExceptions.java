package Game;

class ImpossibleMove extends Exception {
	public ImpossibleMove() {}

	public ImpossibleMove(String msg){
		super(msg);
	}
}

class InvalidCommandException extends Exception {
	public InvalidCommandException() {}

	public InvalidCommandException(String msg) {
		super(msg);
	}
}