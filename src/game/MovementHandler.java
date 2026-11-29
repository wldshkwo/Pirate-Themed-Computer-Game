package game;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

import Player.Player;
import Unit.Ranged;
import Unit.Unit;
import map.HexMap;
import map.HexTile;

public class MovementHandler {
	Player player1;
	Player player2;
	HexMap map;
	
	
	public MovementHandler(Player player1, Player player2, HexMap map) {
		this.player1 = player1;
		this.player2 = player2;
		this.map = map;	
	}
	
	public boolean putUnit(Unit unit, HexTile tile) {
		if (!(unit == null) && !(tile == null)) {
			unit.setTile(tile);
			tile.setUnit(unit);
			return true;
		}
		return false;
	}
	
	public ArrayList<HexTile> getTilesInMovementRange(HexTile tile) {
		Queue<HexTile> unvisitedTiles = new LinkedList<HexTile>();
		Map<HexTile, Integer> visitedTiles = new HashMap<HexTile, Integer>();
		ArrayList<HexTile> tilesInRange = new ArrayList<HexTile>();
		// if tile is not empty
		if (tile.hasUnit()) {
			int movementRange = tile.getUnit().getCurrMovementRange();
			unvisitedTiles.add(tile);
			visitedTiles.put(tile, 0);
			while(!(unvisitedTiles.isEmpty())) {
				HexTile tempTile = unvisitedTiles.poll();
		        int distance = visitedTiles.get(tempTile);
		        if (distance <= movementRange && !(tempTile.hasUnit())) {
		            tilesInRange.add(tempTile);
		        }        
		        else if (distance == movementRange) {
		            continue;
		        }     
		        for (HexTile neighbor : map.getNeighbors(tempTile)) {
		            if (!visitedTiles.containsKey(neighbor)) {
		                visitedTiles.put(neighbor, distance + 1);
		                if(!neighbor.hasUnit()) {
		                	unvisitedTiles.add(neighbor);
		                }
		            }
		        }
			}	
		}
		tilesInRange.remove(tile);
		return tilesInRange;
	}
	
	public ArrayList<HexTile> getTilesInAttackRange(HexTile tile) {
		Queue<HexTile> unvisitedTiles = new LinkedList<HexTile>();
		Map<HexTile, Integer> visitedTiles = new HashMap<HexTile, Integer>();
		ArrayList<HexTile> tilesInAttackRange = new ArrayList<HexTile>();
		// if tile is not empty
		if (tile.hasUnit()) {
			Unit tempUnit = tile.getUnit();
			if(!(tempUnit instanceof Ranged)) {
				int movementRange = tempUnit.getCurrMovementRange();
				// add start tile to unvisited tiles
				unvisitedTiles.add(tile);
				// add start tile to visited tiles, put distance as 0
				visitedTiles.put(tile, 0);
				while(!(unvisitedTiles.isEmpty())) {
					// first in queue
					HexTile tempTile = unvisitedTiles.poll();
					// distance of first in queue
			        int distance = visitedTiles.get(tempTile);
			        // skip if out of range
			        if (distance == movementRange) {
			            continue;
			        }  
			        // check neighbors of first in queue
			        for (HexTile neighbor : map.getNeighbors(tempTile)) {
			        	// if neighbor is unvisited
			            if (!visitedTiles.containsKey(neighbor)) {
			            	// add neighbor to visited tiles, put distance as temp tile + 1
			                visitedTiles.put(neighbor, distance + 1);
			                // add neighbor to unvisited tiles if it doesn't have a unit
			                
			                // add neighbor to unvisited tiles if it has an enemy unit and within distance
			                if((neighbor.hasUnit()) && !(neighbor.getUnit().getPlayer().equals(tempUnit.getPlayer()))) {
			                	tilesInAttackRange.add(neighbor);
			                }
			                if(!neighbor.hasUnit()) {
			                	unvisitedTiles.add(neighbor);
			                }
			            }
			        }
				}
			}
			else {
				int attackRange = 0;
				// if tile is not empty
				if (tile.hasUnit() && tile.getUnit().getCurrMovementRange() > 0) {			
						attackRange = tile.getUnit().getAttackRange();	
					// get tiles in radius of attack range
					for(int qTemp = Math.negateExact(attackRange); 
						qTemp <= attackRange; 
						qTemp++) {
						// get tiles in radius of attack range
						for(int rTemp = Math.max(Math.negateExact(attackRange), (Math.negateExact(qTemp)-attackRange)); 
							rTemp <= Math.min(attackRange, (Math.negateExact(qTemp)+attackRange)); 
							rTemp++) {
							String key = "";
							int q = tile.getQ() + qTemp;
							int r = tile.getR() + rTemp;
							int s = Math.negateExact(q) - r;
							key += String.valueOf(q) + "," + String.valueOf(r) + "," + String.valueOf(s);
							if(map.getMap().containsKey(key) && 
							   map.getTile(key).hasUnit() && 
							   !(map.getTile(key).getUnit().getPlayer().equals(tile.getUnit().getPlayer()))) {
								tilesInAttackRange.add(map.getTile(key));
							}
						}
					}
				}
				return tilesInAttackRange;
			}
		}
		tilesInAttackRange.remove(tile);
		return tilesInAttackRange;
	}
	
	/*
	for each -N ≤ q ≤ +N:
    for each max(-N, -q-N) ≤ r ≤ min(+N, -q+N):
    results.append(axial_add(center, Hex(q, r)))
	 */
	// for ranged unit
	public ArrayList<HexTile> getTilesInAttackRange2(HexTile tile) {	
		ArrayList<HexTile> tilesInAttackRange = new ArrayList<HexTile>();
		// if tile is not empty
		if (tile.hasUnit() && tile.getUnit().getCurrMovementRange() > 0) {			
			int	attackRange = tile.getUnit().getAttackRange();	
			// get tiles in radius of attack range
			for(int qTemp = Math.negateExact(attackRange); 
				qTemp <= attackRange; 
				qTemp++) {
				// get tiles in radius of attack range
				for(int rTemp = Math.max(Math.negateExact(attackRange), (Math.negateExact(qTemp)-attackRange)); 
					rTemp <= Math.min(attackRange, (Math.negateExact(qTemp)+attackRange)); 
					rTemp++) {
					String key = "";
					int q = tile.getQ() + qTemp;
					int r = tile.getR() + rTemp;
					int s = Math.negateExact(q) - r;
					key += String.valueOf(q) + "," + String.valueOf(r) + "," + String.valueOf(s);
					if(map.getMap().containsKey(key) && 
					   map.getTile(key).hasUnit() && 
					   !(map.getTile(key).getUnit().getPlayer().equals(tile.getUnit().getPlayer()))) {
						tilesInAttackRange.add(map.getTile(key));
					}
				}
			}
		}
		return tilesInAttackRange;
	}
	
	public ArrayList<HexTile> findPath(HexTile srcTile, HexTile destTile) {
		ArrayList<HexTile> tilesInRange = new ArrayList<HexTile>();
		if (srcTile.hasUnit()) {
			for (HexTile tile : getTilesInMovementRange(srcTile)) {
				tilesInRange.add(tile);
			}
			if(destTile.hasUnit() && !(destTile.getUnit().isFriend(srcTile.getUnit()))) {
				for (HexTile tile : getTilesInAttackRange(srcTile)) {
					tilesInRange.add(tile);
				}
			}
		}
		Queue<HexTile> unvisitedTiles = new LinkedList<HexTile>();
		ArrayList<HexTile> path = new ArrayList<HexTile>();
		Map<HexTile, HexTile> cameFrom = new HashMap<HexTile, HexTile>();
		
		unvisitedTiles.add(srcTile);
	    cameFrom.put(srcTile, null); 
		// if tile is not empty
		while(!unvisitedTiles.isEmpty()) {
			HexTile tempTile = unvisitedTiles.poll();
			if (tempTile == srcTile || tilesInRange.contains(tempTile)) {
				if (tempTile.equals(destTile)) {
		            while (tempTile != null) {
		                path.add(tempTile); // Add to front to build path from start to end
		                tempTile = cameFrom.get(tempTile);
		            }
		            return path;
		        }		 
		        // Neighbors
		        for (HexTile neighbor : map.getNeighbors(tempTile)) {
		            if (!cameFrom.containsKey(neighbor)) { // If not visited
		                unvisitedTiles.add(neighbor);
		                cameFrom.put(neighbor, tempTile); // Store where we came from
		            }
		        }
			}
		}
		return path;
	}
	
	public ArrayList<HexTile> findMovementPath(HexTile srcTile, HexTile destTile) {
		ArrayList<HexTile> tilesInRange = new ArrayList<HexTile>();
		if (srcTile.hasUnit()) {
			for (HexTile tile : getTilesInMovementRange(srcTile)) {
				tilesInRange.add(tile);
			}
			if(destTile.hasUnit() && !(destTile.getUnit().isFriend(srcTile.getUnit()))) {
				for (HexTile tile : getTilesInAttackRange(srcTile)) {
					tilesInRange.add(tile);
				}
			}
		}
		Queue<HexTile> unvisitedTiles = new LinkedList<HexTile>();
		ArrayList<HexTile> path = new ArrayList<HexTile>();
		Map<HexTile, HexTile> cameFrom = new HashMap<HexTile, HexTile>();
		
		unvisitedTiles.add(srcTile);
	    cameFrom.put(srcTile, null); 
		// if destination tile has enemy unit
	    if(srcTile.hasUnit() && destTile.hasUnit() && !(srcTile.getUnit().getPlayer().equals(destTile.getUnit().getPlayer()))) {
			while(!unvisitedTiles.isEmpty()) {
				// first in queue
				HexTile tempTile = unvisitedTiles.poll();
				// if first in queue is the source or is in tiles within range
				if (tempTile == srcTile || tilesInRange.contains(tempTile)) {
					// if first in queue is the destination
					if (tempTile.equals(destTile)) {
			            while (tempTile != null) {
			                path.add(tempTile); // Add to front to build path from start to end
			                tempTile = cameFrom.get(tempTile);
			            }
			            return path;
			        }		 
			        // Neighbors
			        for (HexTile neighbor : map.getNeighbors(tempTile)) {
			            if (!cameFrom.containsKey(neighbor)) { // If not visited
			            	//if(true) {
			            	if (!neighbor.hasUnit() || (neighbor.hasUnit() && neighbor.equals(destTile))) {
			            		unvisitedTiles.add(neighbor);
			            		cameFrom.put(neighbor, tempTile); // Store where we came from
			            	}
			            }
			        }
				}
			}
	    }
	    // if the destination doesnt have an enemy unit
	    else {
	    	while(!unvisitedTiles.isEmpty()) {
				// first in queue
				HexTile tempTile = unvisitedTiles.poll();
				// if first in queue is the source or is in tiles within range
				if (tempTile == srcTile || tilesInRange.contains(tempTile)) {
					// if first in queue is the destination
					if (tempTile.equals(destTile)) {
			            while (tempTile != null) {
			                path.add(tempTile); // Add to front to build path from start to end
			                tempTile = cameFrom.get(tempTile);
			            }
			            return path;
			        }		 
			        // Neighbors
			        for (HexTile neighbor : map.getNeighbors(tempTile)) {
			            if (!cameFrom.containsKey(neighbor)) { // If not visited
			            	//if(true) {
			            	if (!neighbor.hasUnit()) {
			            		unvisitedTiles.add(neighbor);
			            		cameFrom.put(neighbor, tempTile); // Store where we came from
			            	}
			            }
			        }
				}
			}
	    }
		return path;
	}
	
	public void markTilesInMovementRange(HexTile tile) {
		ArrayList<HexTile> tilesInMovementRange = getTilesInMovementRange(tile);
		for(HexTile tempTile : tilesInMovementRange) {
			tempTile.clearMark();
			tempTile.setAvailable(true);
		}
	}
	
	public void markTilesInAttackRange(HexTile tile) {
		ArrayList<HexTile> tilesInAttackRange = null;
		if (tile.hasUnit()) {
			if (tile.getUnit() instanceof Ranged) {
				tilesInAttackRange = getTilesInAttackRange2(tile);
			}
			else {
				tilesInAttackRange = getTilesInAttackRange(tile);
			}
		}
		for(HexTile tempTile : tilesInAttackRange) {
			//tempTile.clearMark();
			tempTile.setAttack(true);
		}
	}
	
	public void markTilesToPlace(Player player, boolean side) {
		ArrayList<HexTile> tilesToPlace = this.getTilesToPlace(player, side);
		for(HexTile tile: tilesToPlace) {
			tile.setAvailable(true);
		}
	}
	
	public void clearTileMarks() {
		for(HexTile tile : map.getMap().values()) {
			tile.clearMark();
		}
	}
	
	public int getDistance(HexTile tileA, HexTile tileB) {
		int distance;
		distance = (Math.abs(tileA.getQ()-tileB.getQ()) + Math.abs(tileA.getR()-tileB.getR()) + Math.abs(tileA.getS()-tileB.getS())) / 2;
		return distance;
	}
	
	public void moveUnit(Unit unit, HexTile destTile) {
		ArrayList<HexTile> path = this.findMovementPath(unit.getTile(), destTile);
		//System.out.println(tilesInMovementRange.toString());
		if (unit instanceof Ranged && unit.getCurrMovementRange() > 0 && getTilesInAttackRange2(unit.getTile()).contains(destTile) && destTile.hasUnit() && !(destTile.getUnit().isFriend(unit))) {
				unit.attack(destTile.getUnit());
		}
		else {
				for(int i = path.size() - 1, j = unit.getCurrMovementRange(); i >= 0 && j >= 0; i--, j--) {
					HexTile unitTile = unit.getTile();
					//System.out.print(j);
					//System.out.print(unitTile.toString());
					HexTile nextTile = path.get(i);
					if (!nextTile.hasUnit()) {			
						unit.setCurrMovementRange(j);
						unit.setTile(nextTile);
						nextTile.setUnit(unit);
						unitTile.removeUnit();
					}
					else {
						if (!(unit instanceof Ranged) && !(nextTile.getUnit().isFriend(unit))) {
							if(unit.attack(nextTile.getUnit())) {
								HexTile tempTile2 = unit.getTile();
								unit.setTile(nextTile);
								nextTile.setUnit(unit);
								tempTile2.removeUnit();
							}
							unit.setCurrMovementRange(0);
							break;
						}
					}
				}
		}
	}
	
	public ArrayList<HexTile> getTilesToPlace(Player player, boolean side) {
		ArrayList<HexTile> availableTiles = new ArrayList<HexTile>();
		int tempQ;
		String temp;
		// Left
		if(side == true) {
			tempQ = map.getSize()*(-1)+1;
		}
		// Right
		else {
			tempQ = map.getSize()-1;
		}
		temp = String.valueOf(tempQ) + ",0," + String.valueOf(tempQ*(-1));
		HexTile startTile = map.getTile(temp);
		if (!startTile.hasUnit()) {
			availableTiles.add(startTile);
		}
		for(HexTile tile: map.getNeighbors(startTile)) {
			if (!tile.hasUnit()) {
				availableTiles.add(tile);
			}
		}
		return availableTiles;
	}
	
	public void resetMovementPoints() {
		for(Unit unit: player1.getUnits()) {
			unit.resetMovemntRange();
		}
		for(Unit unit: player2.getUnits()) {
			unit.resetMovemntRange();
		}
	}
}
