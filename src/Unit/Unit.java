package Unit;

import Player.Player;
import map.HexTile;

public abstract class Unit {
	protected int unitId;
	protected int health;
	protected int damage;
	protected int defence;
	protected int movementRange;
	protected int currMovementRange;
	protected int attackRange;
	protected int cost;
	
	HexTile tile = null;
	Player player = null;
	
	public Unit(int health, int damage, int defence, int movement_rng, int attack_rng, int cost) {	
		this.health = health;
		this.damage = damage;
		this.defence = defence;
		this.movementRange = movement_rng;
		this.currMovementRange = this.movementRange;
		this.attackRange = attack_rng;
		this.cost = cost;
	}
	
	public boolean attack(Unit target) {
		currMovementRange = 0;
		return target.takeDamage(this.damage);		
	}
	
	public boolean takeDamage(int damage) {
		if(damage - defence > 0) {
			this.health = this.health - damage + defence;
			if(this.health <= 0) {
				//System.out.println(this.toString() + " is dead!");
				this.player.removeUnit(this);
				this.tile.removeUnit();
				this.tile = null;
				this.player = null;
				return true;
			}
		}
		return false;
	}
	
	public HexTile getTile() {
		return tile;
	}
	
	public void setTile(HexTile tile) {
		this.tile = tile;
	}
	
	public Player getPlayer() {
		return player;
	}

	public void setPlayer(Player player) {
		this.player = player;
		
	}
	
	public int getMovementRange() {
		return movementRange;
	}
	
	public int getCurrMovementRange() {
		return this.currMovementRange;
	}
	
	public void setCurrMovementRange(int currMovementRange) {
		this.currMovementRange = currMovementRange;
	}
	
	public void resetMovemntRange() {
		currMovementRange = movementRange;
	}
	
	public int getAttackRange() {
		return attackRange;
	}
	
	public abstract String toStringMap();
	
	public abstract String toStringPlayerVBox();

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}
	
	public boolean isFriend(Unit unit) {
		return this.getPlayer().equals(unit.getPlayer());
	}
	
	public int getCost() {
		return cost;
	}
	
	public void setUnitId(int unitId) {
		this.unitId = unitId;
	}
	
	public int getUnitId() {
		return unitId;
	}
	
	public int getDamage() {
		return damage;
	}
	
	public int getDefence() {
		return defence;
	}
	
	public int getAttackRng() {
		return attackRange;
	}
	
	public String toStringHealth() {
		String str = health + " ♥";
		return str;
	}
}
