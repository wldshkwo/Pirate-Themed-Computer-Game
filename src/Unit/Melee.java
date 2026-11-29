package Unit;

import Player.Player;
import map.HexTile;

public class Melee extends Unit{
	public Melee() {
		super(10, 4, 0, 2, 1, 3);
	}
	
	public Melee(Player player) {
		super(10, 4, 0, 2, 1, 3);
		super.player = player;
	}
	
	public Melee(int health, int damage, int defence, int movement_rng, int attack_rng, int cost, Player player) {	
		super(health, damage, defence, movement_rng, attack_rng, cost);
		super.player = player;
	}
	
	public Melee(int health, int damage, int defence, int movement_rng, int attack_rng, int cost) {	
		super(health, damage, defence, movement_rng, attack_rng, cost);
	}
	
	public String toString() {
		String str = "\nmelee\n";
		if (super.tile != null) {
			str += "tile: " + super.tile.toString() + "\n";
		}
		str += "health: "+ super.health + "\ndamage: " + super.damage + "\ndefence: " + super.defence + "\nmovementRange: " + super.movementRange + "\ncurrMovementRange: " + super.currMovementRange + "\nattackRange: " + super.attackRange + "\ncost: " + super.cost + "\n";
		return str + "id: "+ String.valueOf(super.getUnitId());
	}

	@Override
	public String toStringMap() {
		String str = "";
		str += "Melee\n" + super.getHealth() + " ♥";
		return str;
	}
	
	@Override
	public String toStringPlayerVBox() {
		String str = "";
		str += "Melee, Health: " + super.getHealth() + ", Tile: " + super.getTile().toString();
		return str;
	}
}
