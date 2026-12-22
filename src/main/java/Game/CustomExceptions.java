package Game;

class ImpossibleMove extends Exception {
	public ImpossibleMove(){

	}

	public ImpossibleMove(String msg){
		super(msg);
	}
}