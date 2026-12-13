package Game.Entities;
import java.util.ArrayList;

import Game.Entities.Abilities.Earth;
import Game.Entities.Abilities.Fire;
import Game.Entities.Abilities.Ice;
import Game.Entities.Abilities.Spell;
import java.util.Random;

interface Battle {
	public void receiveDamage(int damage);
	public int getDamage();
}

public abstract class Entity implements Battle{
	protected ArrayList<Spell> skills;

	protected int maxMana;
	protected int maxHealth;

	protected  int basicAttackDamage;

	protected  int currentMana;
	protected  int currentHealth;

	protected boolean isImmuneToFire;
	protected boolean isImmuneToEarth;
	protected boolean isImmuneToIce;

	protected Random random;

	public Entity() {
		random = new Random();
		skills = new ArrayList<Spell>();
		
		// 3 default spells
		skills.add(new Earth(
			random.nextInt(18, 26),
			random.nextInt(20, 31)));
		skills.add(new Fire(
			random.nextInt(18, 26),
			random.nextInt(20, 31)));
		skills.add(new Ice(
			random.nextInt(18, 26),
			random.nextInt(20, 31)));

		int bonus_spells_amount = random.nextInt(1, 4);

		for(int i = 1; i <= bonus_spells_amount; ++i) {
			int spellType = random.nextInt(1, 4);
			switch (spellType) {
				case 1:
					skills.add(new Earth(
						random.nextInt(18, 26),
						random.nextInt(20, 31)));
					break;
				case 2:
					skills.add(new Fire(
						random.nextInt(18, 26),
						random.nextInt(20, 31)));
					break;
				case 3:
					skills.add(new Ice(
						random.nextInt(18, 26),
						random.nextInt(20, 31)));
					break;
			}
		}

		// list of spells is done

	}
	
	public void increaseHealthByValue(int healAmount) {
		currentHealth = Math.min(maxHealth, currentHealth + healAmount);
	}
	
	public void increaseManaByValue(int manaAmount) {
		currentMana = Math.min(maxMana, currentMana + manaAmount);
	}
	
	public int attack(Spell chosenSkill, Entity enemy) {

		int dmg = this.getDamage();

		if(this.currentMana < chosenSkill.getMana()) {
			System.out.println("S-a efectuat un basic attack: " + dmg + "dmg\n");
			enemy.receiveDamage(dmg);
			return dmg;
		}

		System.out.println(chosenSkill.toString());
		currentMana -= chosenSkill.getMana();
		skills.remove(chosenSkill);

		// immunities

		if(enemy.isImmuneToEarth && chosenSkill instanceof Earth ||
			enemy.isImmuneToFire && chosenSkill instanceof Fire ||
			enemy.isImmuneToIce && chosenSkill instanceof Ice) {
				System.out.println("The enemy is immune to " + chosenSkill.getType() + "\nUsed only basic attack\n");
				return this.getDamage();
			}

		enemy.receiveDamage(dmg + chosenSkill.getDamageDealt());

		return dmg + chosenSkill.getDamageDealt();
	}
	
	abstract public int getDamage();

	abstract public void receiveDamage(int damage);
}