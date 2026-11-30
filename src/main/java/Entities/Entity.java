package Entities;
import Abilities.Spell;
import java.util.ArrayList;

interface Battle {
	public void receiveDamage(int damage);
	public int getDamage();
}

public abstract class Entity implements Battle{
	ArrayList<Spell> skills;

	private int maxMana;
	private int maxHealth;

	private int basicAttackDamage;

	private int currentMana;
	private int currentHealth;

	protected boolean isImmuneToFire;
	protected boolean isImmuneToEarth;
	protected boolean isImmuneToIce;

	
	public void increaseHealthByValue(int healAmount) {
		currentHealth = Math.min(maxHealth, currentHealth + healAmount);
	}
	
	public void increaseManaByValue(int manaAmount) {
		currentMana = Math.min(maxMana, currentMana + manaAmount);
	}
	
	public int attack(Spell chosenSkill, Entity enemy) {
		if(this.currentMana < chosenSkill.getMana()) {
			System.out.println("S-a efectuat un basic attack: " + this.getDamage() + "dmg\n");
			enemy.receiveDamage(basicAttackDamage);
			return this.getDamage();
		}

		System.out.println("S-a efectuat un skill attack ( +basicAttack ): " + getDamage(chosenSkill) + "dmg\n");
		currentMana -= chosenSkill.getMana();

		// immunities

		if(isImmuneToEarth == true && chosenSkill.getType() == "earth") {
			System.out.println("The enemy is immune to earth attacks\nReceived only the basic attack\n");
			enemy.receiveDamage(basicAttackDamage);
			return getDamage();
		}
		if(isImmuneToFire == true && chosenSkill.getType() == "fire") {
			System.out.println("The enemy is immune to fire attacks\nReceived only the basic attack\n");
			enemy.receiveDamage(basicAttackDamage);
			return getDamage();
		}
		if(isImmuneToIce == true && chosenSkill.getType() == "ice") {
			System.out.println("The enemy is immune to ice attacks\nReceived only the basic attack\n");
			enemy.receiveDamage(basicAttackDamage);
			return getDamage();
		}

		enemy.receiveDamage(getDamage(chosenSkill));

		return getDamage(chosenSkill);
	}
	
	public int getDamage() {
		return basicAttackDamage;
	}

	public int getDamage(Spell skill) {
		return basicAttackDamage + skill.getDamageDealt();
	}

	public void receiveDamage(int damage) {
		currentHealth = Math.max(0, currentHealth - damage);
	}
}