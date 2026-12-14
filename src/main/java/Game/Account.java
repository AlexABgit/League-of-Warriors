package Game;

import java.util.ArrayList;
import java.util.SortedSet;
import Game.Entities.Character;

public class Account {
	public static class Information {
		Credentials credentials;
		SortedSet<String> favoriteGames;
		String country;
		String playerName;

		public Information(Credentials credentials, SortedSet<String> favoriteGames,
							String playerName, String country) {
			this.credentials = credentials;
			this.favoriteGames = favoriteGames;
			this.country = country;
			this.playerName = playerName;
		}
	}

	Information information;
	ArrayList<Character> characterList;
	int mapsCompleted;

	public Account(ArrayList<Character> characterList, int mapsCompleted, Information information) {
		this.characterList = characterList;
		this.mapsCompleted = mapsCompleted;
		this.information = information;
	}

	public String toString() {
		return "Player name: " + information.playerName
			+ "\nCountry: " + information.country
			+ "\nFavorite games: " + information.favoriteGames
			+ "\nList of characters: " + characterList + "\n";
	}
}

