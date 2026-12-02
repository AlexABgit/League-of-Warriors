package Game.Entities;

import java.util.Random;

public abstract class Character extends Entity {
	private String characterName;
	private int xp;
	protected int currentLevel;

	protected  int strength;
	protected int charisma;
	protected int dexterity;

	public Character(String characterName, int basicAttackDamage, int strength, int charisma, int dexterity) {
		xp = 0;
		currentLevel = 1;

		this.characterName = characterName;

		// Warrior: Strength = 5; Charisma = 3; Dexterity = 2;
		// Mage: Strength = 2; Charisma = 5; Dexterity = 3;
		// Rogue: Strength = 3; Charisma = 2; Dexterity = 5;

		this.strength = strength;
		this.charisma = charisma;
		this.dexterity = dexterity;

		currentHealth = 100;	//entity field
		maxHealth = 100;	//entity field
		
		currentMana = 100;	//entity field
		maxMana = 100;	//entity field

		this.basicAttackDamage = basicAttackDamage;	//entity field

		random = new Random();
	}
}