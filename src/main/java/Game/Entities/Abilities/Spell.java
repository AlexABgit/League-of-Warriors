package Game.Entities.Abilities;

public abstract class Spell{
	private String type;
	private int damageDealt;
	private int manaCost;

	public Spell(String type, int damage, int mana){
		this.type = type;
		this.damageDealt = damage;
		this.manaCost = mana;
	}

	public int getDamageDealt() {
		return damageDealt;
	}

	public int getMana() {
		return manaCost;
	}

	public String getType() {
		return type;
	}

	public String toString() {
		return "Abilitate de tip: " + type
			+ "\nDamage: " + damageDealt
			+ "\nMana cost: " + manaCost + "\n";
	}
}