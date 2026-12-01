package Game;
import java.util.ArrayList;

import Game.Entities.Abilities.*;

public class Game{
	public static void main(String[] args) {
		ArrayList<Spell> spellList = new ArrayList<>();

		spellList.add(new Fire(20, 10));
		spellList.add(new Ice(20, 10));
		spellList.add(new Earth(20, 10));

		for(Spell currentSpell : spellList)
			System.out.println(currentSpell);
	}
}