package Player;

import java.util.ArrayList;

import Unit.Unit;

public class Player {
	private ArrayList<Unit> units;
	private String name = "";
	private int money = 0;
	
	public Player() {
		units = new ArrayList<Unit>();
	}
	
	public Player(String name, int money) {
		units = new ArrayList<Unit>();
		this.name = name;
		this.money = money;
	}
	
	public boolean addUnit(Unit unit) {
		boolean unitAdded = false;
		if(this.money >= unit.getCost()) {
			units.add(unit);
			this.money -= unit.getCost();
		}
		return unitAdded;
	}
	
	public void addUnitLoadGame(Unit unit) {
		units.add(unit);
	}
	
	public Unit removeUnit(Unit unit) {
		if (units.remove(unit)) {
			return unit;
		}
		else {
			return null;
		}
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return this.name;
	}
	
	public ArrayList<Unit> getUnits() {
		return this.units;
	}
	
	public String displayUnits() {
		String str = name + "'s units:\n";
		for(int i = 0; i < units.size(); i++) {
			str += i + ": " + units.get(i).toString() + "\n";
		}
		return str;
	}
	
	public boolean equals(Player player) {
		if(this.name == player.name) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public boolean hasUnits() {
		if(units.isEmpty()) {
			return false;
		}
		else {
			return true;
		}
	}
	
	public void setMoney(int money) {
		this.money = money;
	}
	
	public int getMoney() {
		return this.money;
	}
	
	public String toString() {
		String str = "Player " + name + "\nMoney: " + money + "\n";
		for(Unit unit: getUnits()) {
			str+=unit.toString()+"\n";
		}
		return str;
	}
	
	public boolean hasUnit(int unitId) {
		for(Unit unit: getUnits()) {
			if(unit.getUnitId() == unitId) {
				return true;
			}
		}
		return false;
	}
	
	public Unit getUnit(int unitId) {
		Unit unit = null;
		for(Unit tempUnit: getUnits()) {
			if(tempUnit.getUnitId() == unitId) {
				unit = tempUnit;
				break;
			}
		}
		return unit;
	}
}
