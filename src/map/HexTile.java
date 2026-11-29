package map;

import java.util.Objects;

import Unit.Unit;

public class HexTile {
	private int q;
	private int r;
	private int s;
	
	boolean Selected = false;
	boolean Available = false;
	boolean Attack = false;
	
	Unit unit = null;
	
	public HexTile() {
		this.q = 0;
		this.r = 0;
		this.s = 0;
	}
	
	public HexTile(int q, int r, int s) {
		this.q = q;
		this.r = r;
		this.s = s;
	}
	
	@Override
	public boolean equals(Object hex) {
		if (hex instanceof HexTile) {
			if (this.q == ((HexTile)hex).getQ() && this.r == ((HexTile)hex).getR() && this.s == ((HexTile)hex).getS()) {
				return true;
			}
			else {
				return false;
			}
		}
		else {
			return false;
		}
	}
	
	@Override
    public int hashCode() {
        return Objects.hash(q, r, s);
    }
	
	/*public boolean equals(HexTile hex) {
		if (this.q == hex.getQ() && this.r == hex.getR() && this.s == hex.getS()) {
			return true;
		}
		else {
			return false;
		}
	}*/
	
	// arithmetic operations on hex
	public static HexTile hex_subtract(HexTile a, HexTile b) {
		HexTile hex_subtract = new HexTile(a.getQ() - b.getQ(), a.getR() - b.getR(), a.getS() - b.getS());
	    return hex_subtract;
	}
	
	public static int hex_length(HexTile hex) {
		int hex_length = (Math.abs(hex.getQ()) +  Math.abs(hex.getR()) +  Math.abs(hex.getS())) / 2;
	    return hex_length;
	}

	public static int hex_distance(HexTile a, HexTile b) {
	    return hex_length(hex_subtract(a, b));
	}
	
	public String toString() {
		String str = "";
		str += "[ " + q + ", " + r + ", " + s + " ]";
		return str;
	}	
	
	public String toKey() {
		String key = "";
		key += q + "," + r + "," + s;
		return key;
	}

	// Coordinate operations
	public int getQ() {
		return q;
	}

	public void setQ(int q) {
		this.q = q;
	}

	public int getR() {
		return r;
	}

	public void setR(int r) {
		this.r = r;
	}

	public int getS() {
		return s;
	}

	public void setS(int s) {
		this.s = s;
	}
	
	//Unit operations
	public void setUnit(Unit unit) {
		this.unit = unit;
	}
	
	public void removeUnit() {
		this.unit = null;
	}
	
	public Unit getUnit() {
		return this.unit;
	}
	
	public boolean hasUnit() {
		return (this.unit != null);
	}
	
	public boolean isSelected() {
		return Selected;
	}

	public void setSelected(boolean isSelected) {
		this.Selected = isSelected;
	}

	public boolean isAvailable() {
		return Available;
	}

	public void setAvailable(boolean isAvailable) {
		this.Available = isAvailable;
	}


	public boolean isAttack() {
		return Attack;
	}

	public void setAttack(boolean isAttack) {
		this.Attack = isAttack;
	}
	
	public void clearMark() {
		this.Selected = false;
		this.Available = false;
		this.Attack = false;
	}
}
