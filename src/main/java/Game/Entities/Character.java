package Game.Entities;

import java.util.Random;

import Game.Entities.PlayerClasses.Warrior;

public abstract class Character extends Entity {
	private String characterName;
	private int xp;
	protected int lvl;

	protected  int strength;
	protected int charisma;
	protected int dexterity;

	public Character(String characterName, int basicAttackDamage, int xp, int lvl, int strength, int charisma, int dexterity) {

		super();

		this.xp = xp;
		
		this.lvl = lvl;

		this.characterName = characterName;

		// Warrior: Strength = 5; Charisma = 3; Dexterity = 2;
		// Mage: Strength = 2; Charisma = 5; Dexterity = 3;
		// Rogue: Strength = 3; Charisma = 2; Dexterity = 5;

		this.strength = strength;
		this.charisma = charisma;
		this.dexterity = dexterity;

		maxHealth = 100 + 5 * (lvl - 1);	//entity field
		currentHealth = maxHealth;	//entity field
		
		maxMana = 100 + 5 * (lvl - 1);	//entity field
		currentMana = maxMana;	//entity field

		this.basicAttackDamage = basicAttackDamage;	//entity field
	}

	public String toString() {
		return "Character class: " + this.getClass().getName().substring(28)
				+ "\nCharacter name: " + characterName 
				+ "\nLvl: " + lvl
				+ "\nXp: " + xp + "\n";
	}
}