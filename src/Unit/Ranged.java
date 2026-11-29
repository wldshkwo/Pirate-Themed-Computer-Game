package Unit;

import Player.Player;
import map.HexTile;

public class Ranged extends Unit{
	public Ranged() {
		super(10, 3, 0, 2, 2, 4);
	}
	
	public Ranged(Player player) {
		super(10, 3, 0, 2, 2, 4);
		super.player = player;
	}
	
	public Ranged(int health, int damage, int defence, int movement_rng, int attack_rng, int cost, Player player) {	
		super(health, damage, defence, movement_rng, attack_rng, cost);
		super.player = player;
	}
	
	public Ranged(int health, int damage, int defence, int movement_rng, int attack_rng, int cost) {	
		super(health, damage, defence, movement_rng, attack_rng, cost);
	}
	
	public String toString() {
		String str = "\nranged\n" + "id: " + String.valueOf(super.getUnitId());
		if (super.tile != null) {
			str += "\ntile: " + super.tile.toString();
		}
		str += "\nhealth: "+ super.health + "\ndamage: " + super.damage + "\ndefence: " + super.defence + "\nmovementRange: " + super.movementRange + "\ncurrMovementRange: " + super.currMovementRange + "\nattackRange: " + super.attackRange + "\ncost: " + super.cost;
		return str;
	}
	
	@Override
	public String toStringMap() {
		String str = "";
		str += "Ranged\n" + super.getHealth() + " ♥";
		return str;
	}
	
	@Override
	public String toStringPlayerVBox() {
		String str = "";
		str += "Ranged, Health: " + super.getHealth() + ", Tile: " + super.getTile().toString();
		return str;
	}
	
}
